package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import exceptions.FSException;
import exceptions.NoSuchFileOrDirectory;
import exceptions.NotADirectoryException;
import jakarta.inject.Singleton;

@Singleton
public class PWD extends AbstractCommand implements PWDInterface {
    @Override
    public String execute() throws FSException {
        if (context.getRootInode() == context.getCwd()) {
            return "/";
        }

        StringBuilder pathBuilder = new StringBuilder();
        int currentId = context.getCwd();

        while (currentId != context.getRootInode()) {
            Directory currentDir = (Directory) dataStore.get(currentId);
            if (currentDir == null) throw new NoSuchFileOrDirectory("No parent directory");
            DirectoryEntry parentEntry = currentDir.getEntryByName("..");
            if (parentEntry == null) throw new NotADirectoryException("FATAL: entry is empty");
            int parentId = parentEntry.inodeId();
            String directoryName = dataStore.getNameByInodeId(currentId);

            if (directoryName == null) {
                throw new NoSuchFileOrDirectory("Error: directory parent doesn't exist");
            }


            pathBuilder.insert(0, "/" + directoryName);


            currentId = parentId;

        }
        return pathBuilder.toString();
    }
}
