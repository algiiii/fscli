package business.FileSystem.core;

public interface FileSystemContextInterface {
    void setCwd(int cwd);

    int getCwd();

    int getRootInode();

    void setRootInode(int rootInode);
}
