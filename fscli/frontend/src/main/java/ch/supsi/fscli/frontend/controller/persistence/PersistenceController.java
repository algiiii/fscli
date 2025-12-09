package ch.supsi.fscli.frontend.controller.persistence;

import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.io.File;
import java.io.IOException;

@Singleton
public class PersistenceController implements IPersistenceController {

    private final IPersistenceModel model;

    @Inject
    public PersistenceController(IPersistenceModel model) {
        this.model = model;
    }

    @Override
    public boolean saveToFile(File file) {
        try {
            model.saveToFile(file);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean save() {
        try {
            model.save();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean loadFromFile(File file) {
        try {
            model.loadFromFile(file);
            return true;
        } catch (IOException e) {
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
}
