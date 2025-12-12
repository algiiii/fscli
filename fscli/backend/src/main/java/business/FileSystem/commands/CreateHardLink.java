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
            throw new PathNotFoundException("Source directory not found");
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

            throw new NoSuchFileOrDirectory("no directory");
        }

        if (targetDirInode.getType() != FSType.DIRECTORY) {
            throw new NoSuchFileOrDirectory("it's not a directory");
        }

        Directory targetDir = (Directory) dataStore.get(targetDirInode.getId());

        if (targetDir.getEntryByName(targetFileName) != null) {

            throw new FileAlreadyExistsException("file already exist");
        }

        targetDir.addNewEntry(targetFileName, sourceInode.getId());


        sourceInode.increaseLinkCount();
    }
}
