package business.fileSystemStructure;


import java.time.LocalDateTime;

//TODO Capire se vogliamo gestire i blocchi di dati per i file, i permessi, quindi se abbiamo un utente.
public class INode extends FSObject implements INodeInterface {
    private int id;
    private long size;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    private String owner;
    private String group;
    private int linkCount;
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



