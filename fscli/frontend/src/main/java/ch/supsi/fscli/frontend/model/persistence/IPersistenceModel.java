package ch.supsi.fscli.frontend.model.persistence;

import java.io.File;
import java.io.IOException;

public interface IPersistenceModel {

    void saveToFile(File file) throws IOException;

    void save() throws IOException;

    void loadFromFile(File file) throws IOException;

    File getCurrentFile();

    boolean hasFileSystem();

    boolean hasUnsavedChanges();

    void markAsModified();
}

