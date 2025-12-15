package ch.supsi.fscli.frontend.model.persistence;

import exceptions.FSException;

import java.io.File;
import java.io.IOException;

public interface IPersistenceModel {

    void saveToFile(File file) throws IOException, FSException;

    void save() throws IOException, FSException;

    void loadFromFile(File file) throws IOException, FSException;

    void createNew();

    File getCurrentFile();

    boolean hasFileSystem();

    boolean hasUnsavedChanges();

    void markAsModified();
}

