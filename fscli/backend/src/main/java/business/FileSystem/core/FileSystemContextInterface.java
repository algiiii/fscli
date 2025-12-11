package business.FileSystem.core;

import com.google.inject.ImplementedBy;

@ImplementedBy(FileSystemContext.class)
public interface FileSystemContextInterface {
    void setCwd(int cwd);

    int getCwd();

    int getRootInode();

    void setRootInode(int rootInode);
}
