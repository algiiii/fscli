package business.fileSystemStructure;


public class INode {
    private static int generalId = 0;
    private final int id;
    private final FSType type;
    private int linkCount;

    public INode(FSType type) {
        this.id = generalId;
        this.type = type;
        linkCount = 0;
        generalId++;
    }

    public int getId() {
        return id;
    }

    public FSType getType() {
        return this.type;
    }

    public void increaseLinkCount() {
        linkCount++;
    }

    public void decreaseLinkCount() {
        if (linkCount <= 0)
            return;
        linkCount--;
    }

}




