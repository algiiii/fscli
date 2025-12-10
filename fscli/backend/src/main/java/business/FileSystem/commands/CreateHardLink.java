package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import jakarta.inject.Singleton;

@Singleton
public class CreateHardLink extends AbstractCommand implements CreateHardLinkInterface {

    @Override
    public void execute(String sourcePath, String destPath) throws FSException {
        Inode sourceInode = null;
        try {
            sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("ln", sourcePath, e);
        }
        String targetDirName = pathResolver.getParentPath(destPath);
        String targetFileName = pathResolver.getFileName(destPath);
        Inode targetInode = null;
        try {
            targetInode = pathResolver.resolveOrThrow(destPath, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("ln", destPath, e);
        }

        Directory dir = (Directory) dataStore.get(targetInode.getId());

        //aggiungo alla directory, la nuova entry con lo stesso inode

        dir.addNewEntry(targetFileName, sourceInode.getId());
        sourceInode.increaseLinkCount();


    }
}
