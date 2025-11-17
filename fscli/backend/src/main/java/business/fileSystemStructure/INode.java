package business.fileSystemStructure;


public class INode extends FSObject implements INodeInterface {
    private int id;
    private long size;
    private PermissionInterface permissions;

    public INode(int id, long size, PermissionInterface permissions) {
        this.id = id;
        this.size = size;

    }

    @Override
    public void setPermissions(boolean read, boolean write, boolean execution) {
        permissions.setReadPermission(read);
        permissions.setWritePermission(write);
        permissions.setExecutePermission(execution);
    }


}



