package ch.supsi.fscli.frontend.controller.persistence;

import java.io.File;

public interface IPersistenceController {

    boolean saveToFile(File file);

    boolean save();

    boolean loadFromFile(File file);

    File getCurrentFile();

    boolean hasFileSystem();

    boolean hasCurrentFile();

    boolean hasUnsavedChanges();

    void markAsModified();
}

