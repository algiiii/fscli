package ch.supsi.fscli.frontend.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LogService implements ILogService {

    private static LogService myself;
    private final List<LogObserver> observers = new ArrayList<>();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    protected LogService() {
    }

    public static LogService getInstance() {
        if (myself == null) {
            myself = new LogService();
        }
        return myself;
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
