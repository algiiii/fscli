package ch.supsi.fscli.frontend.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LogService {

    private static LogService instance;
    private final List<LogObserver> observers = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private LogService() {
    }

    public static LogService getInstance() {
        if (instance == null) {
            instance = new LogService();
        }
        return instance;
    }

    public void addObserver(LogObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void removeObserver(LogObserver observer) {
        observers.remove(observer);
    }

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

