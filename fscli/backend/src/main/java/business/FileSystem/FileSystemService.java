package business.FileSystem;

public interface FileSystemService {
    

    void mkdir(String path);

    void touch(String path);

    void cd(String path);

    void rm(String path);

    void rmdir(String path);

    String pwd();
}
