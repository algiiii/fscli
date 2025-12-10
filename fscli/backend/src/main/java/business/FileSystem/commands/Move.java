package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSObject;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;
import jakarta.inject.Singleton;

@Singleton
public class Move extends AbstractCommand implements MoveInterface {

    @Override
    public void execute(String sourcePath, String destPath) throws FSException {
        try {
            Inode sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
            String sourceParentPath = pathResolver.getParentPath(sourcePath);
            Inode sourceParentInode = pathResolver.resolveOrThrow(sourceParentPath, context.getCwd());
            Directory sourceParentDir = (Directory) dataStore.get(sourceParentInode.getId());
            String sourceName = pathResolver.getFileName(sourcePath);

            //Trovo L'inode della dest
            Inode destInode = pathResolver.resolvePath(destPath, context.getCwd());
            if (destInode != null && destInode.getType() == FSType.FILE) {
                // Sovrascrittura file esistente
                String destParentPath = pathResolver.getParentPath(destPath);
                Inode destParentInode = pathResolver.resolveOrThrow(destParentPath, context.getCwd());
                Directory destParentDir = (Directory) dataStore.get(destParentInode.getId());
                String destFileName = pathResolver.getFileName(destPath);

                // Rimuovo file esistente
                destParentDir.removeEntry(destFileName);
                dataStore.remove(destInode.getId());
                inodeRepo.remove(destInode.getId());

                // Sposto sorgente e rinomino
                sourceParentDir.removeEntry(sourceName);
                destParentDir.addNewEntry(destFileName, sourceInode.getId());
                return;
            }
            //sposto nella directory
            if (destInode != null && destInode.getType() == FSType.DIRECTORY) {
                // Sposto dentro directory esistente
                Directory destDir = (Directory) dataStore.get(destInode.getId());
                sourceParentDir.removeEntry(sourceName);
                destDir.addNewEntry(sourceName, sourceInode.getId());
                return;
            }

            //rinomino se path di destinazione non esiste
            String destParentPath = pathResolver.getParentPath(destPath);
            Inode destParentInode = pathResolver.resolveOrThrow(destParentPath, context.getCwd());
            Directory destParentDir = (Directory) dataStore.get(destParentInode.getId());
            String newName = pathResolver.getFileName(destPath);

            sourceParentDir.removeEntry(sourceName);
            destParentDir.addNewEntry(newName, sourceInode.getId());
        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("move", sourcePath, e);
        }


    }
}

