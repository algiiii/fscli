package business.fileSystemStructure;


public class INode {
    private static int generalId = 0;
    private final int id;
    private int linkCount;
    private final FSType type;

    public INode(FSType type) {
        this.id = generalId;
        this.linkCount = 0;
        this.type = type;
        generalId++;
    }

    public int getId() {
        return id;
    }

    public int getLinkCount() {
        return linkCount;
    }

    public void increaseLinkCount() {
        linkCount++;

    }

    public void decreaseLinkCount() {
        linkCount--;
    }

    public FSType getType() {
        return type;
    }


}




