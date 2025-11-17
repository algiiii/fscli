package business.fileSystemStructure;

public interface DirectoryInterface {
    void addNewFile(String name, File file);

    void addNewDirectory(String name, Directory directory);

}
