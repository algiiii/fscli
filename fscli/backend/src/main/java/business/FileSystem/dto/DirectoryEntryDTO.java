package business.FileSystem.dto;

public class DirectoryEntryDTO {
    private int inodeId;
    private String name;

    public DirectoryEntryDTO() {
    }

    public DirectoryEntryDTO(int inodeId, String name) {
        this.inodeId = inodeId;
        this.name = name;
    }

    public int getInodeId() {
        return inodeId;
    }

    public void setInodeId(int inodeId) {
        this.inodeId = inodeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

