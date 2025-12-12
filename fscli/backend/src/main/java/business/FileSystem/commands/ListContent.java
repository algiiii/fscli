package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import jakarta.inject.Singleton;

@Singleton
public class ListContent extends AbstractCommand implements ListContentInterface {
    @Override
    public String execute(String path) throws FSException {
        Inode inode = null;
        try {
            inode = pathResolver.resolveOrThrow(path, context.getCwd());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("ls", path, e);
        }


        if (inode.getType() == FSType.DIRECTORY) {
            Directory parentDir = (Directory) dataStore.get(inode.getId());
            StringBuilder stringBuilder = new StringBuilder();


            for (DirectoryEntry c : parentDir.getEntries()) {
                if (c.name().equals(".") | c.name().equals(".."))
                    continue;
                stringBuilder.append(c.name());
                stringBuilder.append(" ");
            }
            return stringBuilder.toString().trim();
        } else if (inode.getType() == FSType.FILE) {
            return pathResolver.getFileName(path);

        }
        return "";
    }


}


