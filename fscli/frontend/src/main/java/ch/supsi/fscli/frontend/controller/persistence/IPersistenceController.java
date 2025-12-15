package ch.supsi.fscli.frontend.controller.persistence;

import ch.supsi.fscli.frontend.service.PersistenceObserver;

import java.io.File;

public interface IPersistenceController {

    boolean saveToFile(File file);

    boolean save();

    boolean loadFromFile(File file);

    void createNew();

    File getCurrentFile();

    boolean hasFileSystem();

    boolean hasCurrentFile();

    boolean hasUnsavedChanges();

    void markAsModified();

    // Observer pattern methods
    void addObserver(PersistenceObserver observer);

    void removeObserver(PersistenceObserver observer);
}

