package dataaccess.fileSystem;

import business.FileSystem.model.Inode;
import business.FileSystem.model.InodeTable;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.Map;

@Singleton
public class InodeRepository implements InodeRepositoryInterface {
    private final InodeTable inodeTable;

    @Inject
    public InodeRepository(InodeTable inodeTable) {
        this.inodeTable = inodeTable;
    }

    @Override
    public void add(Inode inode) {
        inodeTable.addINode(inode.getId(), inode);
    }

    @Override
    public Inode get(int id) {
        return inodeTable.getInodeById(id);
    }

    @Override
    public void remove(int id) {
        inodeTable.removeInode(id);
    }

    @Override
    public Map<Integer, Inode> getAll() {
        return inodeTable.getAllInodes();
    }

    @Override
    public void clear() {
        inodeTable.clear();
    }
}
