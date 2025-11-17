package business.fileSystemStructure;

public interface PermissionInterface {
    boolean getReadPermission();

    boolean getWritePermission();

    boolean getExecutionPermission();

    void setReadPermission(boolean newPermission);

    void setWritePermission(boolean newPermission);

    void setExecutePermission(boolean newPermission);


}
