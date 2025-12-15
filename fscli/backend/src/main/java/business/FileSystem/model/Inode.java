package business.FileSystem.model;


public class Inode {
    private static int generalId = 0;
    private final int id;
    private final FSType type;
    private int linkCount;

    public Inode(FSType type) {
        this.id = generalId;
        this.type = type;
        linkCount = 0;
        generalId++;
    }

    public Inode(int id, FSType type, int linkCount) {
        this.id = id;
        this.type = type;
        this.linkCount = linkCount;
    }

    public int getId() {
        return id;
    }

    public FSType getType() {
        return this.type;
    }

    public int getLinkCount() {
        return linkCount;
    }

    public void increaseLinkCount() {
        linkCount++;
    }

    public void decreaseLinkCount() {
        if (linkCount <= 0)
            return;
        linkCount--;
    }

    //Messo perchè cosi quando ricarico, non ho duplicati tra gli Id.
    public static void setGeneralId(int id) {
        generalId = id;
    }

    public static int getGeneralId() {
        return generalId;
    }
}




