package business.fileSystemStructure;

public class Permissions implements PermissionInterface {
    //TODO capire se ci sono le categorie, quindi owner, group etc

    private boolean read;
    private boolean write;
    private boolean execute;

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public boolean isWrite() {
        return write;
    }

    public void setWrite(boolean write) {
        this.write = write;
    }

    public boolean isExecute() {
        return execute;
    }

    public void setExecute(boolean execute) {
        this.execute = execute;
    }

    @Override
    public boolean getReadPermission() {
        return this.isRead();

    }

    @Override
    public boolean getWritePermission() {
        return this.isWrite();
    }

    @Override
    public boolean getExecutionPermission() {
        return this.isExecute();
    }

    @Override
    public void setReadPermission(boolean newPermission) {
        this.read = newPermission;
    }

    @Override
    public void setWritePermission(boolean newPermission) {
        this.write = newPermission;
    }

    @Override
    public void setExecutePermission(boolean newPermission) {
        this.execute = newPermission;
    }


}
