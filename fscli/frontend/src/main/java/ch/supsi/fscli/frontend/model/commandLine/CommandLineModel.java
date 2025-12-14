package ch.supsi.fscli.frontend.model.commandLine;

import application.ObservableBackendService;
import application.observer.BackendObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.application.Platform;

@Singleton
public class CommandLineModel implements ICommandLineModel, BackendObserver {

    private final ObservableBackendService backendService;
    private final IOutputModel outputModel;

    @Inject
    public CommandLineModel(ObservableBackendService backendService, IOutputModel outputModel) {
        this.backendService = backendService;
        this.outputModel = outputModel;
        // Register this model as an observer of the backend
        this.backendService.addObserver(this);
    }

    @Override
    public void sendCommand(String entireCommand) {
        // Asynchronously send the command to the backend.
        // The response will be handled by onOutputProduced or onErrorProduced.
        backendService.executeRequestAsync(entireCommand);
    }

    @Override
    public void onOutputProduced(String output) {
        Platform.runLater(() -> {
            if (output != null && !output.isEmpty()) {
                if (output.equals("__CLEAR__")) {
                    outputModel.clear();
                } else {
                    outputModel.printResult(output);
                }
            }
        });
    }

    @Override
    public void onErrorProduced(String error) {
        Platform.runLater(() -> {
            if (error != null && !error.isEmpty()) {
                // Assuming IOutputModel can handle errors, or we can format it here
                outputModel.printResult("Error: " + error);
            }
        });
    }
    
    // It's good practice to have a way to unregister the observer
    public void shutdown() {
        backendService.removeObserver(this);
    }
}
