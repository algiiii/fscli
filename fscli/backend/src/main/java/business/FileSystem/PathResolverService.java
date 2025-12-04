package business.FileSystem;

import business.FileSystem.model.Inode;

public interface PathResolverService {
    Inode resolveOrThrow(String path, int cwd);

    Inode resolvePath(String path, int cwd);

    void setRootInodeId(int rootInodeId);

    String getParentPath(String path);

    String getFileName(String path);

    String[] splitFileName(String fileName);
}
