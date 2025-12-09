package business.FileSystem;

import business.FileSystem.dto.FileSystemDTO;

import java.io.File;
import java.io.IOException;

public interface FileSystemService {


    void mkdir(String path);

    void touch(String path);

    void cd(String path);

    void rm(String path);

    void rmdir(String path);

    String pwd();

    void createHardLink(String sourcePath, String destPath);

    String ls(String path);

    void mv(String source, String dest);

    void createSoftLink(String sourcePath, String destPath);

    /**
     * Exports the current filesystem state as a DTO for serialization.
     *
     */
    FileSystemDTO exportFileSystem();

    /**
     * Saves the current filesystem to a file in JSON format.
     *
     */
    void saveToFile(File file) throws IOException;
}
