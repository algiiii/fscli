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
            // 1. Risoluzione SORGENTE
            Inode sourceInode = pathResolver.resolveOrThrow(sourcePath, context.getCwd());
            String sourceName = pathResolver.getFileName(sourcePath);

            String sourceParentPath = pathResolver.getParentPath(sourcePath);
            Inode sourceParentInode = pathResolver.resolveOrThrow(sourceParentPath, context.getCwd());
            Directory sourceParentDir = (Directory) dataStore.get(sourceParentInode.getId());

            // 2. Risoluzione CARTELLA PADRE DI DESTINAZIONE
            // Invece di risolvere direttamente destPath, risolviamo il genitore.
            // Se "mv a b", genitore è "." (corrente). Se "mv a /tmp/b", genitore è "/tmp".
            String destParentPath = pathResolver.getParentPath(destPath);
            Inode destParentInode = pathResolver.resolveOrThrow(destParentPath, context.getCwd());
            Directory destParentDir = (Directory) dataStore.get(destParentInode.getId());

            String destName = pathResolver.getFileName(destPath);

            // 3. Controllo esistenza DESTINAZIONE
            // Cerchiamo manualmente se esiste 'destName' dentro 'destParentDir'
            DirectoryEntry destEntry = destParentDir.getEntryByName(destName);

            Directory targetDir;  // La directory dove il file finirà effettivamente
            String targetName;    // Il nome finale che avrà il file

            if (destEntry != null) {
                // La destinazione ESISTE
                Inode destInode = inodeRepo.get(destEntry.inodeId()); // Assumendo tu abbia accesso a inodeTable o inodeRepo

                if (destInode.getType() == FSType.DIRECTORY) {
                    // CASO A: La destinazione è una DIRECTORY esistente
                    // Sposto il sorgente DENTRO questa directory mantenendo il nome originale
                    targetDir = (Directory) dataStore.get(destInode.getId());
                    targetName = sourceName;
                } else {
                    // CASO B: La destinazione è un FILE esistente (Sovrascrittura)
                    targetDir = destParentDir;
                    targetName = destName;

                    // Rimuovo il file esistente per far spazio al nuovo
                    targetDir.removeEntry(targetName);
                    dataStore.remove(destInode.getId());
                    inodeRepo.remove(destInode.getId()); // O inodeRepo.remove
                }
            } else {
                // CASO C: La destinazione NON ESISTE (Rinomina / Spostamento semplice)
                // Es. "mv a b" (b non c'è) -> rinomina a in b
                targetDir = destParentDir;
                targetName = destName;
            }


            // 5. ESECUZIONE ATOMICA (Rimuovi e Aggiungi)
            sourceParentDir.removeEntry(sourceName);
            targetDir.addNewEntry(targetName, sourceInode.getId());

        } catch (FSException e) {
            throw FSExceptionWrapper.wrapFS("move", sourcePath, e);
        }

    }
}

