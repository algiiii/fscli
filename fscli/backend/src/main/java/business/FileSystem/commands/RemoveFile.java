package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import jakarta.inject.Singleton;

@Singleton
public class RemoveFile extends AbstractCommand implements RemoveFileInterface {
    @Override
    public void execute(String path) throws FSException {
        if (path.equals("."))
            throw new RuntimeException("invalid argouments");
        String parenthPath = pathResolver.getParentPath(path);
        String fileToRemove = pathResolver.getFileName(path);
        Inode fileInode = pathResolver.resolveOrThrow(path, context.getCwd());
        if (fileInode.getType() != FSType.FILE) {
            throw new RuntimeException("Il tipo  specificato dal path non è un file : impossibile rimuovere");
        }
        inodeRepo.remove(fileInode.getId());
        dataStore.remove(fileInode.getId());

        Inode parentInode = pathResolver.resolveOrThrow(parenthPath, context.getCwd());
        Directory parentDirectory = (Directory) dataStore.get(parentInode.getId());
        parentDirectory.removeEntry(fileToRemove);
    }
}
