package dataaccess.fileSystem;

import business.FileSystem.model.Inode;
import jakarta.inject.Singleton;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Singleton
public class InodeRepository implements InodeRepositoryInterface {
    private final Map<Integer, Inode> inodeMap;

    public InodeRepository() {

        this.inodeMap = new HashMap<>();
    }


    @Override
    public void add(Inode inode) {
        inodeMap.put(inode.getId(), inode);
    }

    @Override
    public Inode get(int id) {
        return inodeMap.get(id);
    }

    @Override
    public void remove(int id) {
        inodeMap.remove(id);
    }

    @Override
    public Map<Integer, Inode> getAll() {
        return Collections.unmodifiableMap(inodeMap);
    }

    @Override
    public void clear() {
        inodeMap.clear();
    }
}
