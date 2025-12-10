package ch.supsi.fscli.frontend.service;

public interface ILogService {
    void addObserver(LogObserver observer);
    void removeObserver(LogObserver observer);
    void log(String message);
}

