package business.FileSystem.model;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class InodeTable {
    private final Map<Integer, Inode> inodeMap;

    public InodeTable() {
        this.inodeMap = new HashMap<>();
    }

    public void addINode(int id, Inode inode) {
        inodeMap.put(id, inode);
    }

    public void removeInode(int id) {
        inodeMap.remove(id);
    }

    public Inode getInodeById(int id) {
        return inodeMap.get(id);
    }

    public Map<Integer, Inode> getAllInodes() {
        return Collections.unmodifiableMap(inodeMap);
    }

    public void clear() {
        inodeMap.clear();
    }
}
