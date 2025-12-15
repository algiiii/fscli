package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.*;
import jakarta.inject.Singleton;

@Singleton
public class RemoveFile extends AbstractCommand implements RemoveFileInterface {
    @Override
    public void execute(String path) throws FSException {
        if (path.equals("."))
            throw new InvalidCommandArgumentException("rm: invalid arguments: .");
        String parenthPath = pathResolver.getParentPath(path);
        String fileToRemove = pathResolver.getFileName(path);
        Inode fileInode = null;
        try {
            fileInode = pathResolver.resolveOrThrow(path, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("rm", path, e);

        }
        if (fileInode.getType() == FSType.DIRECTORY) {

            throw new NotAFileException("rm:" + fileToRemove + " is not a file");
        }

        inodeRepo.remove(fileInode.getId());
        dataStore.remove(fileInode.getId());

        Inode parentInode = pathResolver.resolveOrThrow(parenthPath, context.getCwd());
        Directory parentDirectory = (Directory) dataStore.get(parentInode.getId());
        parentDirectory.removeEntry(fileToRemove);
    }
}
