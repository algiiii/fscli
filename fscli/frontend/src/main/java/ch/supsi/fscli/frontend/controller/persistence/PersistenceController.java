package ch.supsi.fscli.frontend.controller.persistence;

import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import ch.supsi.fscli.frontend.model.persistence.PersistenceModel;

import java.io.File;
import java.io.IOException;

public class PersistenceController implements IPersistenceController {

    private static PersistenceController instance;
    private final IPersistenceModel model;

    private PersistenceController() {
        this.model = PersistenceModel.getInstance();
    }

    public static PersistenceController getInstance() {
        if (instance == null) {
            instance = new PersistenceController();
        }
        return instance;
    }

    @Override
    public boolean saveToFile(File file) {
        try {
            model.saveToFile(file);
            System.out.println("Filesystem saved to: " + file.getAbsolutePath());
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean save() {
        try {
            model.save();
            System.out.println("Filesystem saved to current file");
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean loadFromFile(File file) {
        try {
            model.loadFromFile(file);
            System.out.println("Filesystem loaded from: " + file.getAbsolutePath());
            return true;
        } catch (IOException e) {
            System.err.println("Failed to load filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public File getCurrentFile() {
        return model.getCurrentFile();
    }

    @Override
    public boolean hasFileSystem() {
        return model.hasFileSystem();
    }

    @Override
    public boolean hasCurrentFile() {
        return model.getCurrentFile() != null;
    }

    @Override
    public boolean hasUnsavedChanges() {
        return model.hasUnsavedChanges();
    }

    @Override
    public void markAsModified() {
        model.markAsModified();
    }
}

