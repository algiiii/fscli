package business.fileSystemStructure;

import java.util.Map;

public interface DirectoryInterface {
    void addNewFile(String name, File file);

    void addNewDirectory(String name, Directory directory);

    String getDirectoryName();

    void setDirectoryName(String newName);

    DirectoryInterface getParentDirectory();

    Map<String, FSObject> getStructure();


}
