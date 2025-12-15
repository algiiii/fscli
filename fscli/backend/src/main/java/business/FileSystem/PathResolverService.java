package business.FileSystem;

import business.FileSystem.model.Inode;
import com.google.inject.ImplementedBy;
import exceptions.FSException;
import exceptions.PathNotFoundException;

@ImplementedBy(PathResolver.class)
public interface PathResolverService {
    Inode resolveOrThrow(String path, int cwd) throws FSException;

    Inode resolvePath(String path, int cwd) throws FSException;

    void setRootInodeId(int rootInodeId);

    String getParentPath(String path);

    String getFileName(String path);

    String[] splitFileName(String fileName);
}
