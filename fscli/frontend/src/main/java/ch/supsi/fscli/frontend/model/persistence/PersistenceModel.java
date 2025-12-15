package ch.supsi.fscli.frontend.model.persistence;

import application.persistence.FileSystemPersistenceInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;

@Singleton
public class PersistenceModel implements IPersistenceModel {

    private final FileSystemPersistenceInterface persistence;

    @Inject
    public PersistenceModel(FileSystemPersistenceInterface persistence) {
        this.persistence = persistence;
    }

    @Override
    public void saveToFile(File file) throws IOException, FSException {
        persistence.saveToFile(file);
    }

    @Override
    public void save() throws IOException, FSException {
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
    public void createNew() {
        persistence.createNew();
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

