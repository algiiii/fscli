package business.FileSystem;
/*
 * potrebbe essere fatto tutto senza utilizzare le classi directory e file,
 * basterebbe che quando chiamo la funzione add Directory, o add File il tipo dell'inode
 * diventi del tipo che voglio creare.
 * */

import business.FileSystem.model.*;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepository;
import dataaccess.fileSystem.InodeRepositoryInterface;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import javax.xml.crypto.Data;
import java.util.Map;

@Singleton
public class FileSystem implements FileSystemService {

    private final InodeRepositoryInterface inodeRepo;
    private final DataStoreInterface dataStore;
    private final PathResolverService pathResolver;
    private int rootInodeId;
    private int cwd;

    //path Resolver


    @Inject
    public FileSystem(InodeRepositoryInterface inodeRepo,
                      DataStoreInterface dataStore,
                      PathResolverService pathResolver) {
        this.inodeRepo = inodeRepo;
        this.dataStore = dataStore;
        this.pathResolver = pathResolver;
        initializeFileSystem();
    }


    private void initializeFileSystem() {
        Inode rootInode = new Inode(FSType.DIRECTORY);
        rootInodeId = rootInode.getId();
        Directory root = new Directory("/");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeRepo.add(rootInode);
        dataStore.add(rootInodeId, root);
        cwd = rootInodeId;
        pathResolver.setRootInodeId(rootInodeId);
    }

    @Override
    public void createDirectory(String path) {
        // Da rivedere questa parte per la gestione dei path
        String parentPath = getParentPath(path);
        String dirName = getFileName(path);
        // 1. Cerco il parent
        Inode parentDirInode = pathResolver.resolveOrThrow(parentPath, cwd);
        if (parentDirInode.getType() != FSType.DIRECTORY)
            throw new RuntimeException("mkdir: stai cercando di creare un directory in una non directory");

        //L'inode della nuova directory
        Inode dirInode = new Inode(FSType.DIRECTORY);
        inodeRepo.add(dirInode);
        //Creo la directory
        Directory currentDir = new Directory(dirName);
        currentDir.addNewEntry(".", dirInode.getId());
        currentDir.addNewEntry("..", parentDirInode.getId());
        dataStore.add(dirInode.getId(), currentDir);
        //Aggiungo alla directory parent
        Directory parentDirectory = (Directory) dataStore.get(parentDirInode.getId());
        parentDirectory.addNewEntry(dirName, dirInode.getId());

    }

    @Override
    public void createFile(String path) {
        String parentPath = getParentPath(path);
        String fileName = getFileName(path);
        Inode parentDir = pathResolver.resolveOrThrow(parentPath, cwd);
        if (parentDir.getType() != FSType.DIRECTORY)
            throw new RuntimeException("touch: stai cercando di creare un file in una non directory");

        String[] split = splitFileName(fileName);
        File currentFile = new File(split[0], split[1]);
        Inode fileInode = new Inode(FSType.FILE);
        inodeRepo.add(fileInode);
        dataStore.add(fileInode.getId(), currentFile);

        Directory parentNode = (Directory) dataStore.get(parentDir.getId());
        parentNode.addNewEntry(fileName, fileInode.getId());
    }


    @Override
    public void cd(String path) {
        Inode targetInode = pathResolver.resolveOrThrow(path, cwd);
        if (targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("cd: non è una directory: " + path);
        }
        cwd = targetInode.getId();
    }

    /*
     *
     * Funziona perchè quando risolvo il percorso mi prende anche le
     * */

    @Override
    public void rm(String path) {
        if (path.equals("."))
            throw new RuntimeException("invalid argouments");
        String parenthPath = getParentPath(path);
        String fileToRemove = getFileName(path);
        Inode fileInode = pathResolver.resolveOrThrow(path, cwd);
        if (fileInode.getType() != FSType.FILE) {
            throw new RuntimeException("Il tipo  specificato dal path non è un file : impossibile rimuovere");
        }
        inodeRepo.remove(fileInode.getId());
        dataStore.remove(fileInode.getId());

        Inode parentInode = pathResolver.resolveOrThrow(parenthPath, cwd);
        Directory parentDirectory = (Directory) dataStore.get(parentInode.getId());
        parentDirectory.removeEntry(fileToRemove);

    }

    @Override
    public void rmdir(String path) {
        String parentPath = getParentPath(path);
        String dirToRemoveName = getFileName(path);

        Inode parentInode = pathResolver.resolveOrThrow(parentPath, cwd);
        Directory parentDirectory = (Directory) dataStore.get(parentInode.getId());

        DirectoryEntry entryToRemove = parentDirectory.getEntryByName(dirToRemoveName);

        if (entryToRemove == null) {
            throw new RuntimeException("Directory non trovata: " + dirToRemoveName);
        }

        if (entryToRemove.inodeId() == cwd) {
            throw new RuntimeException("Impossibile rimuovere la directory corrente.");
        }

        Inode inodeToRemove = inodeRepo.get(entryToRemove.inodeId());

        if (inodeToRemove.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("Il path specificato non è una directory");
        }


        dataStore.remove(inodeToRemove.getId());
        inodeRepo.remove(inodeToRemove.getId());

        parentDirectory.removeEntry(dirToRemoveName);
    }

    @Override
    public String pwd() {

        if (rootInodeId == cwd) {
            return "/";
        }

        StringBuilder pathBuilder = new StringBuilder();
        int currentId = cwd;

        while (currentId != rootInodeId) {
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


    public Inode resolvePath(String path) {
        return pathResolver.resolvePath(path, cwd);
    }

    //UTILITIES METHODS
    private String[] splitFileName(String fileName) {
        String[] split;
        split = fileName.split("\\.");
        return split;
    }

    private String getParentPath(String path) {
        if (path == null || path.isEmpty()) {
            return ".";
        }
        // Normalizzo eventuali slash finali
        path = path.replaceAll("/$", "");
        // Se il path non contiene '/' → parent = cwd (.)
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash == -1) {
            return "."; // la directory corrente
        }
        // Se il path è della forma "/nome" → parent = root "/"
        if (lastSlash == 0) {
            return "/";
        }
        // Altrimenti prendo la parte prima dell’ultimo slash
        return path.substring(0, lastSlash);
    }

    //utilities
    private String getFileName(String path) {
        int tmp = path.lastIndexOf('/');
        return path.substring(tmp + 1);
    }
}
