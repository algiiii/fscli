package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.File;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import jakarta.inject.Singleton;

@Singleton
public class CreateFile extends AbstractCommand implements CreateFileInterface {

    @Override
    public void execute(String path) throws FSException {
        String parentPath = pathResolver.getParentPath(path);
        String fileName = pathResolver.getFileName(path);
        Inode parentDir = pathResolver.resolveOrThrow(parentPath, context.getCwd());
        if (parentDir.getType() != FSType.DIRECTORY)
            throw new RuntimeException("touch: stai cercando di creare un file in una non directory");

        String[] split = pathResolver.splitFileName(fileName);
        File currentFile = new File(split[0], split[1]);
        Inode fileInode = new Inode(FSType.FILE);
        inodeRepo.add(fileInode);
        dataStore.add(fileInode.getId(), currentFile);

        Directory parentNode = (Directory) dataStore.get(parentDir.getId());
        parentNode.addNewEntry(fileName, fileInode.getId());
    }
}
