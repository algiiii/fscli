package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.File;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import exceptions.FileAlreadyExistsException;
import jakarta.inject.Singleton;

import javax.swing.*;

@Singleton
public class CreateFile extends AbstractCommand implements CreateFileInterface {

    @Override
    public void execute(String path) throws FSException {
        String parentPath = pathResolver.getParentPath(path);
        String fileName = pathResolver.getFileName(path);
        Inode parentDir = null;


        try {
            parentDir = pathResolver.resolveOrThrow(parentPath, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("touch", path, e);
        }
        Directory parentNode = (Directory) dataStore.get(parentDir.getId());
        if (parentNode.getEntryByName(fileName) != null)
            throw new FileAlreadyExistsException(fileName + " FIle already exist");
        File currentFile;
        String[] split = pathResolver.splitFileName(fileName);
        if (split.length != 2)
            currentFile = new File(split[0], null);
        else
            currentFile = new File(split[0], split[1]);


        Inode fileInode = new Inode(FSType.FILE);
        inodeRepo.add(fileInode);
        dataStore.add(fileInode.getId(), currentFile);


        parentNode.addNewEntry(fileName, fileInode.getId());
    }
}
