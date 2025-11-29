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

    public FileSystem() {
        this.inodeTable = new InodeTable();
        this.dataStore = new HashMap<>();
        initializeFileSystem();
    }

    private void initializeFileSystem() {
        INode rootInode = new INode(FSType.DIRECTORY);
        rootInodeId = rootInode.getId();
        Directory root = new Directory("..");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeTable.addINode(rootInode.getId(), rootInode);
        dataStore.put(rootInodeId, root);

    }

    private INode resolvePath(String path) {
        if (path.equals("/"))
            return inodeTable.getInodeById(rootInodeId);

        String[] components = path.split("/");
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

    private String getParentPath(String path) {
        int tmp = path.lastIndexOf('/');
        return tmp == 0 ? "/" : path.substring(0, tmp);
    }

    private String getFileName(String path) {
        int tmp = path.lastIndexOf('/');
        return path.substring(tmp + 1);
    }
}
