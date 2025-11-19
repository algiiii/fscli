package business.fileSystemStructure;

import java.util.Map;

public class Directory extends FSObject implements DirectoryInterface {
    private Map<String, FSObject> children;

    public Directory(final String name, Directory parent) {
        super(name, parent);

    }

    //pensato due metodi diversi perchè cosi in base ai vari comandi chiamo il comando corretto
    @Override
    public void addNewFile(String name, File file) {
        children.put(name, file);

    }

    @Override
    public void addNewDirectory(String name, Directory directory) {
        children.put(name, directory);
    }

    @Override
    public String getDirectoryName() {
        return super.getName();
    }

    @Override
    public void setDirectoryName(String newName) {
        super.setName(newName);
    }

    @Override
    public DirectoryInterface getParentDirectory() {
        return super.getParent();
    }

    @Override
    public Map<String, FSObject> getStructure() {
        return this.children;
    }

}

