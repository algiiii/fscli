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

        if (parentDir.getType() != FSType.DIRECTORY) {
            //TODO deve throware un exception

            return;
        }
        String[] split = fileName.split("\\.");
        File currentFile = new File(split[0], split[1]);
        Inode fileInode = new Inode(FSType.FILE);
        inodeRepo.add(fileInode);
        dataStore.add(fileInode.getId(), currentFile);

        Directory parentNode = (Directory) dataStore.get(parentDir.getId());
        parentNode.addNewEntry(fileName, fileInode.getId());
    }

    //UTILITIES METHODS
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

    @Override
    public void cd(String path) {
        Inode targetInode = pathResolver.resolveOrThrow(path, cwd);
        if (targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("cd: non è una directory: " + path);
        }
        cwd = targetInode.getId();
    }


    public Inode resolvePath(String path) {
        return pathResolver.resolvePath(path, cwd);
    }

}
