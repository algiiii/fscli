package business.FileSystem;

import business.FileSystem.dto.FileSystemDTO;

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

    FileSystemDTO exportFileSystem();

    void importFileSystem(FileSystemDTO dto);

    void reset();
}
