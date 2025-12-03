package business.FileSystem;

public interface FileSystemService {
    void createDirectory(String path);

    void createFile(String path);

    void cd(String path);
}
