package business.fileSystemStructure;
/*
 * potrebbe essere fatto tutto senza utilizzare le classi directory e file,
 * basterebbe che quando chiamo la funzione add Directory, o add File il tipo dell'inode
 * diventi del tipo che voglio creare.
 * */

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

@Singleton
public class FileSystem {
    private final InodeTable inodeTable;
    private final Map<Integer, FSObject> dataStore;
    private int rootInodeId;
    private int cwd;

    //path Resolver
    private PathResolver pathResolver;

    @Inject
    public FileSystem(InodeTable inodeTable,
                      Map<Integer, FSObject> datastore,
                      PathResolver pathResolver) {
        this.inodeTable = inodeTable;
        this.dataStore = datastore;
        this.pathResolver = pathResolver;
        initializeFileSystem();
    }


    private void initializeFileSystem() {
        INode rootInode = new INode(FSType.DIRECTORY);
        rootInodeId = rootInode.getId();
        Directory root = new Directory("/");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeTable.addINode(rootInode.getId(), rootInode);
        dataStore.put(rootInodeId, root);
        cwd = rootInodeId;
        pathResolver.setRootInodeId(rootInodeId);
    }

    public void createDirectory(String path) {
        // Da rivedere questa parte per la gestione dei path
        String parentPath = getParentPath(path);
        String dirName = getFileName(path);
        // 1. Cerco il parent
        INode parentDirInode = pathResolver.resolveOrThrow(parentPath, cwd);
        //L'inode della nuova directory
        INode dirInode = new INode(FSType.DIRECTORY);
        inodeTable.addINode(dirInode.getId(), dirInode);
        //Creo la directory
        Directory currentDir = new Directory(dirName);
        currentDir.addNewEntry(".", dirInode.getId());
        currentDir.addNewEntry("..", parentDirInode.getId());
        dataStore.put(dirInode.getId(), currentDir);
        //Aggiungo alla directory parent
        Directory parentDirectory = (Directory) dataStore.get(parentDirInode.getId());
        parentDirectory.addNewEntry(dirName, dirInode.getId());

    }

    public void createFile(String path) {
        String parentPath = getParentPath(path);
        String fileName = getFileName(path);
        INode parentDir = pathResolver.resolveOrThrow(parentPath, cwd);

        if (parentDir.getType() != FSType.DIRECTORY) {
            //TODO deve throware un exception

            return;
        }
        String[] split = fileName.split("\\.");
        File currentFile = new File(split[0], split[1]);
        INode fileInode = new INode(FSType.FILE);
        inodeTable.addINode(fileInode.getId(), fileInode);
        dataStore.put(fileInode.getId(), currentFile);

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


    public void cd(String path) {
        INode targetInode = pathResolver.resolveOrThrow(path, cwd);
        if (targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("cd: non è una directory: " + path);
        }
        cwd = targetInode.getId();
    }


    public INode resolvePath(String path) {
        return pathResolver.resolvePath(path, cwd);
    }

}
