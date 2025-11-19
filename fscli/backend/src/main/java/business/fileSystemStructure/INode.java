package business.fileSystemStructure;


import java.time.LocalDateTime;

public class INode implements INodeInterface {
    private static int generalId = 0;
    private int id;
    //   private long size;
    private final LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    //    private String owner;
    //  private String group;
    private int linkCount;
    //private PermissionInterface permissions;

    public INode() {
        id = generalId;
        generalId++;
        creationDate = LocalDateTime.now();
    }


    @Override
    public void setModificationDate(LocalDateTime newDate) {
        this.modificationDate = newDate;
    }

    @Override
    public LocalDateTime getModificationDate() {
        return this.modificationDate;
    }

    @Override
    public LocalDateTime getCreationDate() {
        return this.creationDate;
    }

    @Override
    public void incrementLinkCount() {
        this.linkCount++;
    }


}




