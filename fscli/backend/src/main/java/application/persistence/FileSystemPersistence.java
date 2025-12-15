package application.persistence;

import business.FileSystem.dto.FileSystemDTO;
import business.serialization.FileSystemSnapshotInterface;
import business.serialization.SerializerInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;

@Singleton
public class FileSystemPersistence implements FileSystemPersistenceInterface {
    private final FileSystemSnapshotInterface snapshot;
    private final SerializerInterface serializer;
    private File currentFile;
    private boolean hasUnsavedChanges;

    @Inject
    public FileSystemPersistence(FileSystemSnapshotInterface snapshot, SerializerInterface serializer) {
        this.snapshot = snapshot;
        this.serializer = serializer;
        this.currentFile = null;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void saveToFile(File file) throws IOException, FSException {
        FileSystemDTO dto = snapshot.createSnapshot();
        serializer.saveToFile(dto, file);
        this.currentFile = file;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        FileSystemDTO dto = serializer.loadFromFile(file);
        snapshot.restoreSnapshot(dto);
        this.currentFile = file;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void createNew() {
        snapshot.resetToEmpty();
        this.currentFile = null;
        this.hasUnsavedChanges = false;
    }

    @Override
    public File getCurrentFile() {
        return currentFile;
    }

    @Override
    public boolean hasUnsavedChanges() {
        return hasUnsavedChanges;
    }

    @Override
    public void markAsModified() {
        this.hasUnsavedChanges = true;
    }
}
