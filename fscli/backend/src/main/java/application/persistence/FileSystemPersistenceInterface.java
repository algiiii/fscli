package application.persistence;

import java.io.File;
import java.io.IOException;

/**
 * Interface for filesystem persistence operations.
 */
public interface FileSystemPersistenceInterface {

    /**
     * Saves the current filesystem state to the specified file.
     *
     * @param file the target file to save to
     * @throws IOException if an I/O error occurs during saving
     */
    void saveToFile(File file) throws IOException;

    /**
     * Checks if the filesystem has unsaved changes.
     *
     * @return true if there are unsaved changes, false otherwise
     */
    boolean hasUnsavedChanges();

    /**
     * Gets the current file associated with the filesystem (if any).
     *
     * @return the current file, or null if not associated with any file
     */
    File getCurrentFile();

    /**
     * Sets the current file associated with the filesystem.
     *
     * @param file the file to associate
     */
    void setCurrentFile(File file);
}

