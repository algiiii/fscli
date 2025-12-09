package ch.supsi.fscli.frontend.controller.persistence;

import java.io.File;

/**
 * Interface for the persistence controller.
 */
public interface IPersistenceController {

    /**
     * Saves the filesystem to the specified file.
     *
     * @param file the target file
     * @return true if save was successful, false otherwise
     */
    boolean saveToFile(File file);

    /**
     * Saves the filesystem to the current file.
     *
     * @return true if save was successful, false otherwise
     */
    boolean save();

    /**
     * Gets the current file associated with the filesystem.
     *
     * @return the current file, or null if not set
     */
    File getCurrentFile();

    /**
     * Checks if a filesystem is available for saving.
     *
     * @return true if a filesystem is available
     */
    boolean hasFileSystem();

    /**
     * Checks if the current file is set (for "Save" vs "Save As" logic).
     *
     * @return true if a current file is set
     */
    boolean hasCurrentFile();
}

