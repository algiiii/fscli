package ch.supsi.fscli.frontend.service;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Singleton
public class LogService implements ILogService {

    private final List<LogObserver> observers = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Inject
    public LogService() {
    }

    @Override
    public void addObserver(LogObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(LogObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        String formattedMessage = "[" + timestamp + "] " + message;
        notifyObservers(formattedMessage);
    }

    private void notifyObservers(String message) {
        for (LogObserver observer : observers) {
            observer.onLogMessage(message);
        }
    }
}
