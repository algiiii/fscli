package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.File;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import jakarta.inject.Singleton;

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

        String[] split = pathResolver.splitFileName(fileName);
        File currentFile = new File(split[0], split[1]);
        Inode fileInode = new Inode(FSType.FILE);
        inodeRepo.add(fileInode);
        dataStore.add(fileInode.getId(), currentFile);

        Directory parentNode = (Directory) dataStore.get(parentDir.getId());
        parentNode.addNewEntry(fileName, fileInode.getId());
    }
}
