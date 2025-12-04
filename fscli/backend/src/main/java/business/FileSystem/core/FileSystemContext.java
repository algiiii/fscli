package business.FileSystem.core;

import jakarta.inject.Singleton;

@Singleton
public class FileSystemContext implements FileSystemContextInterface {
    private int cwd;
    private int rootInode;

    @Override
    public int getCwd() {
        return cwd;
    }

    @Override
    public void setCwd(int cwd) {
        this.cwd = cwd;
    }

    @Override
    public int getRootInode() {
        return rootInode;
    }

    @Override
    public void setRootInode(int rootInode) {
        this.rootInode = rootInode;
    }
}
