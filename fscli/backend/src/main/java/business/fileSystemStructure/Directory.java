package business.fileSystemStructure;

import java.util.Map;

public class Directory extends FSObject {
    private Map<String, FSObject> children;

    public Directory(final String name, Directory parent) {
        super(name, parent);

    }

    public Map<String, FSObject> getChildren() {
        return children;
    }

    public void setChildren(Map<String, FSObject> children) {
        this.children = children;
    }

    public void addEntry(String name, FSObject object) {
        children.put(name, object);
    }

    public FSObject getEntry(String name) {
        return children.get(name);
    }

    public void removeEntry(String name) {
        children.remove(name);
    }
//TODO CAPire dove mettere la creazione dell'hardLink


}

