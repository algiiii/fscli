package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import business.FileSystem.model.SoftLink;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import jakarta.inject.Singleton;

@Singleton
public class CreateSoftLink extends AbstractCommand implements CreateSoftLinkInterface {
    @Override
    public void execute(String target, String linkPositionPath) throws FSException {

        String linkName = pathResolver.getFileName(linkPositionPath);
        String parentPath = pathResolver.getParentPath(linkPositionPath);

        SoftLink link = new SoftLink(linkName, target);

        Inode inode = new Inode(FSType.SOFT_LINK);
        //capire se fare il set del target path nell'inode


        inodeRepo.add(inode);
        dataStore.add(inode.getId(), link);
        Inode parentInode = null;
        try {
            parentInode = pathResolver.resolveOrThrow(parentPath, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("ln -s", parentPath, e);
        }
        Directory parentDir = (Directory) dataStore.get(parentInode.getId());
        parentDir.addNewEntry(linkName, inode.getId());
    }
}
