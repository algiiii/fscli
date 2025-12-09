package business.FileSystem;

import business.FileSystem.model.Inode;
import exceptions.PathNotFoundException;

public interface PathResolverService {
    Inode resolveOrThrow(String path, int cwd) throws PathNotFoundException;

    Inode resolvePath(String path, int cwd) throws PathNotFoundException;

    void setRootInodeId(int rootInodeId);

    String getParentPath(String path);

    String getFileName(String path);

    String[] splitFileName(String fileName);
}
