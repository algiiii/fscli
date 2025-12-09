package application.persistence;

import java.io.File;
import java.io.IOException;

public interface FileSystemPersistenceInterface {

    void saveToFile(File file) throws IOException;

    void loadFromFile(File file) throws IOException;

    boolean hasUnsavedChanges();

    void markAsModified();

    File getCurrentFile();

    void setCurrentFile(File file);
}

