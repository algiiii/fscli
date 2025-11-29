
package business.fileSystemStructure;


public class DirectoryEntry {
    private final String name;
    private final int id;

    public DirectoryEntry(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}
