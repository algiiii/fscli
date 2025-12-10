package application.persistence;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;

@ImplementedBy(FileSystemPersistence.class)
public interface FileSystemPersistenceInterface {

    void saveToFile(File file) throws IOException, FSException;

    void loadFromFile(File file) throws IOException;

    boolean hasUnsavedChanges();

    void markAsModified();

    File getCurrentFile();

    void setCurrentFile(File file);
}

