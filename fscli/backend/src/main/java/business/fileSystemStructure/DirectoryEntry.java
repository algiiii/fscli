
package business.fileSystemStructure;


public record DirectoryEntry(int inodeId, String name) {
    @Override
    public int inodeId() {
        return inodeId;
    }
}
