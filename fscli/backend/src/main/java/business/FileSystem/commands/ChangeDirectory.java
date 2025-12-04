package business.FileSystem.commands;

import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import jakarta.inject.Singleton;

@Singleton
public class ChangeDirectory extends AbstractCommand implements ChangeDirectoryInterface {
    @Override
    public void execute(String path) {
        Inode targetInode = pathResolver.resolveOrThrow(path, context.getCwd());
        if (targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("cd: non è una directory: " + path);
        }
        context.setCwd(targetInode.getId());
    }
}
