package business.fileSystemStructure;


public class INode {
    private static int generalId = 0;
    private final int id;
    private final FSType type;

    public INode(FSType type) {
        this.id = generalId;
        this.type = type;
        generalId++;
    }

    public int getId() {
        return id;
    }

    public FSType getType() {
        return this.type;
    }


}




