package business.fileSystemStructure;
/*
 * potrebbe essere fatto tutto senza utilizzare le classi directory e file,
 * basterebbe che quando chiamo la funzione add Directory, o add File il tipo dell'inode
 * diventi del tipo che voglio creare.
 * */

import java.util.HashMap;
import java.util.Map;

public class FileSystem {
    InodeTable inodeTable = new InodeTable();

    Map<Integer, FSObject> fileSystemTree = new HashMap<>();
    private final Directory root;
    private final int actualptr;

    public FileSystem() {
        root = new Directory("..");
        root.addEntry("..", root.getInodeId());
        actualptr = root.getInodeId();
        inodeTable.addInode(root.getInodeId(), root.getInode());
    }

    public void addDirectory(String name) {
        
    }


}
