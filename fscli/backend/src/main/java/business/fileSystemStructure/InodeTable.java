package business.fileSystemStructure;

import java.util.HashMap;
import java.util.Map;

//ha il ruolo di contenere tutti gli inode del FS, questo per poi poterli risolvere ed utilizzare
public class InodeTable {
    private final Map<Integer, INode> iNodeMap = new HashMap<>();

    public void addInode(int id, INode inode) {
        iNodeMap.put(id, inode);
    }

    public INode getInode(int id) {
        return iNodeMap.get(id);
    }


    public void remove(int id) {
        iNodeMap.remove(id);

    }

}
