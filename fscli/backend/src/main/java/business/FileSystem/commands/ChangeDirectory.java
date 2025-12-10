package business.FileSystem.commands;

import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import exceptions.NotADirectoryException;
import jakarta.inject.Singleton;

@Singleton
public class ChangeDirectory extends AbstractCommand implements ChangeDirectoryInterface {
    @Override
    public void execute(String path) throws FSException {
        Inode targetInode = null;
        try {
            targetInode = pathResolver.resolveOrThrow(path, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("cd", path, e);
        }
        context.setCwd(targetInode.getId());
    }
}
