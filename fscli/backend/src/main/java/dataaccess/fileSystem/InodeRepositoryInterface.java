package dataaccess.fileSystem;

import business.FileSystem.model.Inode;

import java.util.Map;

public interface InodeRepositoryInterface {
    void add(Inode inode);

    Inode get(int id);

    void remove(int id);

    Map<Integer, Inode> getAll();

    void clear();
}
