package ch.supsi.fscli.frontend.model.persistence;

import java.io.File;
import java.io.IOException;

/**
 * Interface for the persistence model in the frontend.
 */
public interface IPersistenceModel {

    /**
     * Saves the filesystem to the specified file.
     *
     * @param file the target file
     * @throws IOException if an I/O error occurs
     */
    void saveToFile(File file) throws IOException;

    /**
     * Saves the filesystem to the current file.
     *
     * @throws IOException if an I/O error occurs or no current file is set
     */
    void save() throws IOException;

    /**
     * Gets the current file associated with the filesystem.
     *
     * @return the current file, or null if not set
     */
    File getCurrentFile();

    /**
     * Checks if a filesystem is currently loaded.
     *
     * @return true if a filesystem is available
     */
    boolean hasFileSystem();

    /**
     * Checks if the filesystem has unsaved changes.
     *
     * @return true if there are unsaved changes
     */
    boolean hasUnsavedChanges();
}

