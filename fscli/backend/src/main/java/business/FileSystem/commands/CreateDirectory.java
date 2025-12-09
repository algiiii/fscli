package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.NotADirectoryException;
import exceptions.PathNotFoundException;
import jakarta.inject.Singleton;

@Singleton
public class CreateDirectory extends AbstractCommand implements CreateDirectoryInterface {
    @Override
    public void execute(String path) {
        String parentPath = pathResolver.getParentPath(path);
        String dirName = pathResolver.getFileName(path);
        // 1. Cerco il parent
        Inode parentDirInode = null;
        try {
            parentDirInode = pathResolver.resolveOrThrow(parentPath, context.getCwd());
        } catch (FSException e) {
            //log service --> problema deciso a runtime
        }
        /*
        if (parentDirInode.getType() != FSType.DIRECTORY)
            throw new RuntimeException("mkdir: stai cercando di creare un directory in una non directory");

         */

        //L'inode della nuova directory
        Inode dirInode = new Inode(FSType.DIRECTORY);
        inodeRepo.add(dirInode);
        //Creo la directory
        Directory currentDir = new Directory(dirName);
        currentDir.addNewEntry(".", dirInode.getId());
        currentDir.addNewEntry("..", parentDirInode.getId());
        dataStore.add(dirInode.getId(), currentDir);
        //Aggiungo alla directory parent
        Directory parentDirectory = (Directory) dataStore.get(parentDirInode.getId());
        parentDirectory.addNewEntry(dirName, dirInode.getId());

    }
}
