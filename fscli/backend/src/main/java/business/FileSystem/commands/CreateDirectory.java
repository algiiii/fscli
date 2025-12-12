package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.*;
import jakarta.inject.Singleton;

@Singleton
public class CreateDirectory extends AbstractCommand implements CreateDirectoryInterface {
    @Override
    public void execute(String path) throws FSException {
        String parentPath = pathResolver.getParentPath(path);
        String dirName = pathResolver.getFileName(path);
        // 1. Cerco il parent
        Inode parentDirInode = null;
        try {
            parentDirInode = pathResolver.resolveOrThrow(parentPath, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("mkdir", path, e);
        }
        Directory parentDirectory = (Directory) dataStore.get(parentDirInode.getId());
        if (parentDirectory.getEntryByName(dirName) != null) {

            throw new DirectoryAlreadyExist(dirName + " ERROR : Directory already exist");
        }

        //L'inode della nuova directory
        Inode dirInode = new Inode(FSType.DIRECTORY);
        inodeRepo.add(dirInode);
        //Creo la directory
        Directory currentDir = new Directory(dirName);
        currentDir.addNewEntry(".", dirInode.getId());
        currentDir.addNewEntry("..", parentDirInode.getId());
        dataStore.add(dirInode.getId(), currentDir);
        //Aggiungo alla directory parent

        parentDirectory.addNewEntry(dirName, dirInode.getId());

    }
}
