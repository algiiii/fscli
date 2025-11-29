
package business.fileSystemStructure;


public class DirectoryEntry {
    private final int inodeId;
    private final String name;

    public DirectoryEntry(int inodeId, String name) {
        this.inodeId = inodeId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getInodeId() {
        return inodeId;
    }


}
