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
    private int rootInodeNumber;

    public FileSystem() {
        this.inodeTable = new InodeTable();
        this.dataStore = new HashMap<>();
        inizializeFileSystem();
    }

    private void inizializeFileSystem() {
        INode rootInode = new INode(FSType.DIRECTORY);
        rootInodeNumber = rootInode.getId();
        Directory root = new Directory("..");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeTable.addINode(rootInode.getId(), rootInode);
        dataStore.put(rootInodeNumber, root);

    }
    

}
