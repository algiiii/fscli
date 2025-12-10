package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import jakarta.inject.Singleton;

@Singleton
public class CreateHardLink extends AbstractCommand implements CreateHardLinkInterface {

    @Override
    public void execute(String sourcePath, String destPath) throws FSException {
        Inode sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
        if (sourceInode == null) {
            throw new RuntimeException("ln: failed to access: " + sourcePath + ": no such file or directory");
        }

        if (sourceInode.getType() == FSType.DIRECTORY) {
            throw new RuntimeException("ln: " + sourcePath + ": Is a directory (hard link not allowed)");
        }
        String targetDirName = pathResolver.getParentPath(destPath);
        String targetFileName = pathResolver.getFileName(destPath);
        Inode targetInode = pathResolver.resolveOrThrow(destPath, context.getCwd());

        if (targetInode == null || targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("ln: target directory does not exist");
        }

        Directory dir = (Directory) dataStore.get(targetInode.getId());

        //aggiungo alla directory, la nuova entry con lo stesso inode

        dir.addNewEntry(targetFileName, sourceInode.getId());
        sourceInode.increaseLinkCount();


    }
}
