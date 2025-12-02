package business.fileSystemStructure;
/*
 * potrebbe essere fatto tutto senza utilizzare le classi directory e file,
 * basterebbe che quando chiamo la funzione add Directory, o add File il tipo dell'inode
 * diventi del tipo che voglio creare.
 * */

import java.util.HashMap;
import java.util.Map;


public class FileSystem {
    private final InodeTable inodeTable;
    private final Map<Integer, FSObject> dataStore;
    private int rootInodeId;
    private int cwd;

    //path Resolver
    private PathResolver pathResolver;

    public FileSystem(final InodeTable inodeTable, final HashMap<Integer, FSObject> datastore) {
        this.inodeTable = inodeTable;
        this.dataStore = datastore;
        initializeFileSystem();
    }

    public FileSystem() {
        this(new InodeTable(), new HashMap<>());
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
        this.pathResolver = new PathResolver(inodeTable, dataStore, rootInodeId);
    }


    public void createDirectory(String path) {
        // Da rivedere questa parte per la gestione dei path
        String parentPath = getParentPath(path);
        String dirName = getFileName(path);

        INode parentDir = pathResolver.resolvePath(path, cwd);

        while (parentDir == null) {

//            createDirectory(parentPath);
//            parentDir = pathResolver.resolvePath(path, cwd);
//            parentPath = getParentPath(parentPath);
            System.out.println("parent non esiste ");
            return;
        }

        if (parentDir.getType() != FSType.DIRECTORY) {
            return;
            //TODO Throware una exception
        }
        //L'inode della nuova directory
        INode dirInode = new INode(FSType.DIRECTORY);
        inodeTable.addINode(dirInode.getId(), dirInode);

        //Creo la directory
        Directory currentDir = new Directory(dirName);
        currentDir.addNewEntry(".", dirInode.getId());
        currentDir.addNewEntry("..", parentDir.getId());
        dataStore.put(dirInode.getId(), currentDir);


        //Aggiungo alla directory parent
        Directory parentDirectory = (Directory) dataStore.get(parentDir.getId());
        parentDirectory.addNewEntry(dirName, dirInode.getId());

    }

    public void createFile(String path) {
        String parentPath = getParentPath(path);
        String fileName = getFileName(path);
        INode parentDir = pathResolver.resolvePath(parentPath, cwd);

        while (parentDir == null) {

            createDirectory(parentPath);
            parentDir = pathResolver.resolvePath(parentPath, cwd);
            parentPath = getParentPath(parentPath);
        }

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

    public void createHardLink(String sourcePath, String linkPath) {

        INode sourceInode = pathResolver.resolvePath(sourcePath, cwd);
        if (sourceInode.getType() == FSType.DIRECTORY) {

            //TODO THROWare exception, non si può creare hardLink con directory
            return;
        }
        String parentPath = getParentPath(linkPath);
        String linkName = getFileName(linkPath);

        INode parentDir = pathResolver.resolvePath(parentPath, cwd);
        if (parentDir == null) {
            //TODO THroware che non trova nulla perchè vuoto
            return;

        }
        Directory parentDirectory = (Directory) dataStore.get(parentDir.getId());

        parentDirectory.addNewEntry(linkName, sourceInode.getId());
        sourceInode.increaseLinkCount();

    }

    public void createSoftLink(String targetPath, String linkPath) {
        String parentPath = getParentPath(linkPath);
        String linkName = getFileName(linkPath);
        INode parentInode = pathResolver.resolvePath(parentPath, cwd);
        if (parentInode == null) {
            //TODO devo throware exceptions
            return;
        }


        //creo l'inode per il soft link
        INode softLinkInode = new INode(FSType.SOFT_LINK);
        inodeTable.addINode(softLinkInode.getId(), softLinkInode);

        //aggiungo una new entry al parent
        Directory parent = (Directory) dataStore.get(parentInode.getId());
        parent.addNewEntry(linkName, softLinkInode.getId());

    }

    private String getParentPath(String path) {
        int tmp = path.lastIndexOf('/');
        return tmp == 0 ? "/" : path.substring(0, tmp);
    }

    private String getFileName(String path) {
        int tmp = path.lastIndexOf('/');
        return path.substring(tmp + 1);
    }


    public void cd(String path) {
        INode targetInode = pathResolver.resolvePath(path, cwd);

        if (targetInode == null) {
            throw new RuntimeException("cd: percorso non valido: " + path);
        }

        if (targetInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("cd: non è una directory: " + path);
        }


        cwd = targetInode.getId();
    }

    public INode resolvePath(String path) {
        return pathResolver.resolvePath(path, cwd);
    }
}
