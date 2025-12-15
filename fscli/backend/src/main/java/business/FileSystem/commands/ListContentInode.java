package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;

public class ListContentInode extends AbstractCommand implements ListContentInodeInterface {
    @Override
    public String execute(String path) throws FSException {
        Inode dirInode = null;
        try {
            dirInode = pathResolver.resolveOrThrow(path, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("ls", path, e);
        }
        Directory parentDir = (Directory) dataStore.get(dirInode.getId());
        StringBuilder stringBuilder = new StringBuilder();
        for (DirectoryEntry c : parentDir.getEntries()) {
            if (c.name().equals(".") | c.name().equals(".."))
                continue;
            stringBuilder.append(c.name()).append(" ").append(c.inodeId());
            stringBuilder.append(" \n ");
        }
        return stringBuilder.toString();
    }
}
