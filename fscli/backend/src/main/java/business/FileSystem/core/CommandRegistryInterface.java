package business.FileSystem.core;

public interface CommandRegistryInterface {

    void cd(String path);

    void mkdir(String path);

    void touch(String path);

    String pwd(String path);

    void rmdir(String path);

    void rm(String path);

    void createHardLink(String sourcePath, String destPath);

    String ls(String path);

    void mv(String source, String dest);

    void createSoftLink(String source, String dest);
}
