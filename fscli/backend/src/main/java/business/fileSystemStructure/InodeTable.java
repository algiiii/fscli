package business.fileSystemStructure;

import java.util.HashMap;
import java.util.Map;

//ha il ruolo di contenere tutti gli inode del FS, questo per poi poterli risolvere ed utilizzare
public class InodeTable {
    private final Map<Integer, INode> inodeMap;

    public InodeTable() {
        this.inodeMap = new HashMap<>();

    }

    public void addINode(int id, INode inode) {
        inodeMap.put(id, inode);
    }


    public void removeInode(int id) {
        inodeMap.remove(id);
    }

    public INode getInodeById(int id) {
        return inodeMap.get(id);
    }

}
