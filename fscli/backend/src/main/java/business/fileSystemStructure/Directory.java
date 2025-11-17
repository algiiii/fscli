package business.fileSystemStructure;

import java.util.List;
import java.util.Map;

public class Directory extends FSObject implements DirectoryInterface {
    private Map<String, FSObject> children;

    //pensato due metodi diversi perchè cosi in base ai vari comandi chiamo il comando corretto
    @Override
    public void addNewFile(String name, File file) {
        children.put(name, file);

    }

    @Override
    public void addNewDirectory(String name, Directory directory) {
        children.put(name, directory);
    }
}
