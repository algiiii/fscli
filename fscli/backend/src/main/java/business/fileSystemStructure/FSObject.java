package business.fileSystemStructure;
/*
 *oggetto astratto che uso per mettere in relazione un Inode e il nome della directory/file.
 *
 */


public abstract class FSObject {
    private final String name;
    private final INode inode;

    FSObject(String name, FSType type) {
        this.name = name;
        inode = new INode(type);
    }

    public String getName() {
        return name;
    }

    public int getInodeId() {
        return inode.getId();

    }

    public INode getInode() {
        return this.inode;
    }

}

