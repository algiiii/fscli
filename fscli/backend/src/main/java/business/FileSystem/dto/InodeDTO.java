package business.FileSystem.dto;

import business.FileSystem.model.FSType;

public class InodeDTO {
    private int id;
    private FSType type;
    private int linkCount;

    public InodeDTO() {
    }

    public InodeDTO(int id, FSType type, int linkCount) {
        this.id = id;
        this.type = type;
        this.linkCount = linkCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public FSType getType() {
        return type;
    }

    public void setType(FSType type) {
        this.type = type;
    }

    public int getLinkCount() {
        return linkCount;
    }

    public void setLinkCount(int linkCount) {
        this.linkCount = linkCount;
    }
}

