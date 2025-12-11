package application.persistence;

import business.FileSystem.FileSystemService;
import business.FileSystem.dto.FileSystemDTO;
import business.JsonSerializerBusiness;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;

@Singleton
public class FileSystemPersistence implements FileSystemPersistenceInterface {

    private final FileSystemService fileSystemService;
    private final JsonSerializerBusiness jsonSerializer;
    private File currentFile;
    private boolean hasUnsavedChanges;

    @Inject
    public FileSystemPersistence(FileSystemService fileSystemService, JsonSerializerBusiness jsonSerializer) {
        this.fileSystemService = fileSystemService;
        this.jsonSerializer = jsonSerializer;
        this.currentFile = null;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void saveToFile(File file) throws IOException, FSException {
        FileSystemDTO dto = fileSystemService.exportFileSystem();
        jsonSerializer.saveToFile(dto, file);
        this.currentFile = file;
        this.hasUnsavedChanges = false;
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        FileSystemDTO dto = jsonSerializer.loadFromFile(file);
        fileSystemService.importFileSystem(dto);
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

    @Override
    public void markAsModified() {
        this.hasUnsavedChanges = true;
    }
}
