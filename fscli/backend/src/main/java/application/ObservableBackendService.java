package application;

import application.interpreter.InterpreterInterface;
import application.observer.BackendObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Singleton
public class ObservableBackendService {

    private final InterpreterInterface interpreter;
    private final List<BackendObserver> observers = new ArrayList<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor(); // Per eseguire i comandi in background

    @Inject
    public ObservableBackendService(InterpreterInterface interpreter) {
        this.interpreter = interpreter;
    }

    public void addObserver(BackendObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(BackendObserver observer) {
        observers.remove(observer);
    }

    // Il nuovo metodo ASINCRONO che il frontend chiamerà
    public void executeRequestAsync(String request) {
        executor.submit(() -> {
            try {
                String result = interpreter.executeRequest(request);
                notifyOutput(result);
            } catch (Exception e) {
                notifyError(e.getMessage());
            }
        });
    }

    private void notifyOutput(String output) {
        // Usiamo una copia per evitare problemi di concorrenza se un observer si rimuove durante la notifica
        for (BackendObserver observer : new ArrayList<>(observers)) {
            observer.onOutputProduced(output);
        }
    }

    private void notifyError(String error) {
        for (BackendObserver observer : new ArrayList<>(observers)) {
            observer.onErrorProduced(error);
        }
    }
    
    // Metodo per chiudere l'executor quando l'applicazione termina
    public void shutdown() {
        executor.shutdown();
    }
}
