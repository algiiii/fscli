package application.persistence;

import business.FileSystem.FileSystemService;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.io.File;
import java.io.IOException;

@Singleton
public class FileSystemPersistence implements FileSystemPersistenceInterface {

    private final FileSystemService fileSystemService;
    private File currentFile;
    private boolean hasUnsavedChanges;

    @Inject
    public FileSystemPersistence(FileSystemService fileSystemService) {
        this.fileSystemService = fileSystemService;
        this.currentFile = null;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void saveToFile(File file) throws IOException {
        fileSystemService.saveToFile(file);
        this.currentFile = file;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        fileSystemService.loadFromFile(file);
        this.currentFile = file;
        this.hasUnsavedChanges = false;
    }

    @Override
    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    @Override
    public File getCurrentFile() {
        return currentFile;
    }

    @Override
    public void setCurrentFile(File file) {
        this.currentFile = file;
    }

    public void markAsModified() {
        this.hasUnsavedChanges = true;
    }
}

