package business.FileSystem.commands;

import business.FileSystem.model.*;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import exceptions.NotADirectoryException;
import jakarta.inject.Singleton;

@Singleton
public class Move extends AbstractCommand implements MoveInterface {

    @Override
    public void execute(String sourcePath, String destPath) throws FSException {
        if (destPath.length() > 1 && destPath.endsWith("/")) {
            destPath = destPath.substring(0, destPath.length() - 1);
        }

        try {
            Inode sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
            String sourceName = pathResolver.getFileName(sourcePath);

            String sourceParentPath = pathResolver.getParentPath(sourcePath);
            Inode sourceParentInode = pathResolver.resolveOrThrow(sourceParentPath, context.getCwd());
            Directory sourceParentDir = (Directory) dataStore.get(sourceParentInode.getId());

            String destParentPath = pathResolver.getParentPath(destPath);
            Inode destParentInode = pathResolver.resolveOrThrow(destParentPath, context.getCwd());
            Directory destParentDir = (Directory) dataStore.get(destParentInode.getId());

            String destName = pathResolver.getFileName(destPath);

            DirectoryEntry destEntry = destParentDir.getEntryByName(destName);

            Directory targetDir;
            String targetName;

            if (destEntry != null) {
                Inode destInode = inodeRepo.get(destEntry.inodeId()); // Assumendo tu abbia accesso a inodeTable o inodeRepo

                if (destInode.getType() == FSType.DIRECTORY) {
                    targetDir = (Directory) dataStore.get(destInode.getId());
                    targetName = sourceName;
                } else {
                    targetDir = destParentDir;
                    targetName = destName;

                    targetDir.removeEntry(targetName);
                    dataStore.remove(destInode.getId());
                    inodeRepo.remove(destInode.getId()); // O inodeRepo.remove
                }
            } else {
                targetDir = destParentDir;
                targetName = destName;
            }


            sourceParentDir.removeEntry(sourceName);
            targetDir.addNewEntry(targetName, sourceInode.getId());

        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("move", sourcePath, e);
        }

    }
}

