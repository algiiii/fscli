package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.*;
import jakarta.inject.Singleton;

@Singleton
public class CreateHardLink extends AbstractCommand implements CreateHardLinkInterface {

    @Override
    public void execute(String sourcePath, String destPath) throws FSException {
        Inode sourceInode;
        try {
            sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
        } catch (FSException e) {
            throw new NoSuchFileOrDirectory("no such file or directory");
        }

        if (sourceInode.getType() == FSType.DIRECTORY) {

            throw new NoSuchFileOrDirectory("you already are in this directory");
        }

        String targetDirPath = pathResolver.getParentPath(destPath);
        String targetFileName = pathResolver.getFileName(destPath);

        Inode targetDirInode;
        try {
            targetDirInode = pathResolver.resolveOrThrow(targetDirPath, context.getCwd());
        } catch (FSException e) {

            throw new NoSuchFileOrDirectory("no such file or directory");
        }

        if (targetDirInode.getType() != FSType.DIRECTORY) {
            throw new NotADirectoryException(targetDirPath);
        }

        Directory targetDir = (Directory) dataStore.get(targetDirInode.getId());

        if (targetDir.getEntryByName(targetFileName) != null) {

            throw new FileAlreadyExistsException(destPath);
        }

        targetDir.addNewEntry(targetFileName, sourceInode.getId());


        sourceInode.increaseLinkCount();
    }
}
