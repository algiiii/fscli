package ch.supsi.fscli.frontend.model.persistence;

import application.persistence.FileSystemPersistenceInterface;
import ch.supsi.fscli.frontend.model.ApplicationContext;

import java.io.File;
import java.io.IOException;

public class PersistenceModel implements IPersistenceModel {

    private static PersistenceModel instance;
    private final FileSystemPersistenceInterface persistence;

    private PersistenceModel() {
        this.persistence = ApplicationContext.getInstance().getPersistence();
    }

    public static PersistenceModel getInstance() {
        if (instance == null) {
            instance = new PersistenceModel();
        }
        return instance;
    }

    @Override
    public void saveToFile(File file) throws IOException {
        persistence.saveToFile(file);
    }

    @Override
    public void save() throws IOException {
        File currentFile = persistence.getCurrentFile();
        if (currentFile == null) {
            throw new IOException("No file is currently associated with the filesystem");
        }
        persistence.saveToFile(currentFile);
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        persistence.loadFromFile(file);
    }

    @Override
    public File getCurrentFile() {
        return persistence.getCurrentFile();
    }

    @Override
    public boolean hasFileSystem() {
        return true;
    }

    @Override
    public boolean hasUnsavedChanges() {
        return persistence.hasUnsavedChanges();
    }

    @Override
    public void markAsModified() {
        persistence.markAsModified();
    }
}

