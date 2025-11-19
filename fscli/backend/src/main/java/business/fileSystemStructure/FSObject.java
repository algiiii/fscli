
package business.fileSystemStructure;


public abstract class FSObject {
    private String name;
    private DirectoryInterface parent;
    private INodeInterface inode;

    public FSObject(final String name, final Directory parent) {
        this.name = name;
        this.parent = parent;
        inode = new INode();
    }

    public String getName() {
        return this.name;
    }

    public void setName(String newName) {
        this.name = newName;
    }

    public DirectoryInterface getParent() {
        return this.parent;
    }


}
