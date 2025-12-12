package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import exceptions.NoSuchFileOrDirectory;
import exceptions.NotADirectoryException;
import jakarta.inject.Singleton;

@Singleton
public class RemoveDirectory extends AbstractCommand implements RemoveDirectoryInterface {
    @Override
    public void execute(String path) throws FSException {
        try {
            String parentPath = pathResolver.getParentPath(path);
            String dirToRemoveName = pathResolver.getFileName(path);

            Inode parentInode = pathResolver.resolveOrThrow(parentPath, context.getCwd());
            Directory parentDirectory = (Directory) dataStore.get(parentInode.getId());

            DirectoryEntry entryToRemove = parentDirectory.getEntryByName(dirToRemoveName);
            if (entryToRemove == null)
                throw new NoSuchFileOrDirectory("entry not foud");


            Inode inodeToRemove = inodeRepo.get(entryToRemove.inodeId());

            if (inodeToRemove.getType() != FSType.DIRECTORY) {
                
                throw new NotADirectoryException("not a directory");
            }
            dataStore.remove(inodeToRemove.getId());
            inodeRepo.remove(inodeToRemove.getId());

            parentDirectory.removeEntry(dirToRemoveName);
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("rmdir", path, e);
        }
    }
}
