package ch.supsi.fscli.frontend.controller.persistence;

import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import ch.supsi.fscli.frontend.service.PersistenceObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Singleton
public class PersistenceController implements IPersistenceController {

    private final IPersistenceModel model;
    private final List<PersistenceObserver> observers = new ArrayList<>();

    @Inject
    public PersistenceController(IPersistenceModel model) {
        this.model = model;
    }

    @Override
    public boolean saveToFile(File file) {
        try {
            model.saveToFile(file);
            System.out.println("Filesystem saved to: " + file.getAbsolutePath());
            notifyObservers(); // Notify: no more unsaved changes
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (FSException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean save() {
        try {
            model.save();
            System.out.println("Filesystem saved to current file");
            notifyObservers(); // Notify: no more unsaved changes
            return true;
        } catch (IOException e) {
            System.err.println("Failed to save filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (FSException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean loadFromFile(File file) {
        try {
            model.loadFromFile(file);
            System.out.println("Filesystem loaded from: " + file.getAbsolutePath());
            notifyObservers(); // Notify: fresh load, no unsaved changes
            return true;
        } catch (IOException e) {
            System.err.println("Failed to load filesystem: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (FSException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void createNew() {
        model.createNew();
        System.out.println("New filesystem created");
        notifyObservers(); // Notify: new filesystem, no unsaved changes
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
        notifyObservers(); // Notify: there are now unsaved changes
    }

    // Observer pattern implementation
    @Override
    public void addObserver(PersistenceObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(PersistenceObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        boolean hasChanges = hasUnsavedChanges();
        boolean hasFile = hasCurrentFile();
        for (PersistenceObserver observer : observers) {
            observer.onPersistenceStateChanged(hasChanges, hasFile);
        }
    }
}

