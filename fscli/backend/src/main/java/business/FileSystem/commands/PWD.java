package business.FileSystem.commands;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import exceptions.FSException;
import jakarta.inject.Singleton;

@Singleton
public class PWD extends AbstractCommand implements PWDInterface {

    //IN THIS CLASS, THE EXCEPTIONS ARE WAY MORE "SERIOUS", SO WE DO NOT WANT TO CATCH THEM
    @Override
    public String execute() throws FSException {
        if (context.getRootInode() == context.getCwd()) {
            return "/";
        }

        StringBuilder pathBuilder = new StringBuilder();
        int currentId = context.getCwd();

        while (currentId != context.getRootInode()) {
            Directory currentDir = (Directory) dataStore.get(currentId);
            if (currentDir == null) throw new RuntimeException("Errore critico: Inode orfano " + currentId);
            DirectoryEntry parentEntry = currentDir.getEntryByName("..");
            if (parentEntry == null) throw new RuntimeException("Corruzione FS: Manca entry '..' in " + currentId);
            int parentId = parentEntry.inodeId();
            //TODO da vedere  è giusto cosi o bisogna cambiare, potrebbe essere necessario guardare nelle entity del padre e non in tutto il datastore
            String directoryName = dataStore.getNameByInodeId(currentId);

            if (directoryName == null) {
                throw new RuntimeException("Errore: Impossibile trovare il nome della directory nell'inode padre");
            }


            pathBuilder.insert(0, "/" + directoryName);


            currentId = parentId;

        }
        return pathBuilder.toString();
    }
}
