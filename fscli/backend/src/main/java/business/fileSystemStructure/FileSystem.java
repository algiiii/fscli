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
    private int currentNodeId;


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
        currentNodeId = rootInodeId;
    }


    public INode resolvePath(String path) {
        int cwdId;
        if (path.equals("/"))
            return inodeTable.getInodeById(rootInodeId);


        String[] components = path.split("/");
        if (path.startsWith("/")) {
            cwdId = rootInodeId;
        }

        int currentInodeId = rootInodeId;
        for (String c : components) {
            if (c.isEmpty()) continue;
            INode currentInode = inodeTable.getInodeById(currentInodeId);
            if (currentInode.getType() != FSType.DIRECTORY)
                //TODO throware exception
                return null;
            Directory currentDir = (Directory) dataStore.get(currentInodeId);
            DirectoryEntry currentEntry = currentDir.getEntryByName(c);
            if (currentEntry == null) {
                //TODO throware exception
                return null;
            }
            currentInodeId = currentEntry.inodeId();

        }
        return inodeTable.getInodeById(currentInodeId);
    }

    public void createDirectory(String path) {
        // Da rivedere questa parte per la gestione dei path
        String parentPath = getParentPath(path);
        String dirName = getFileName(path);

        INode parentDir = resolvePath(parentPath);

        while (parentDir == null) {

            createDirectory(parentPath);
            parentDir = resolvePath(parentPath);
            parentPath = getParentPath(parentPath);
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
        INode parentDir = resolvePath(parentPath);

        while (parentDir == null) {

            createDirectory(parentPath);
            parentDir = resolvePath(parentPath);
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

        INode sourceInode = resolvePath(sourcePath);
        if (sourceInode.getType() == FSType.DIRECTORY) {

            //TODO THROWare exception, non si può creare hardLink con directory
            return;
        }
        String parentPath = getParentPath(linkPath);
        String linkName = getFileName(linkPath);

        INode parentDir = resolvePath(parentPath);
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
        INode parentInode = resolvePath(parentPath);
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
}
