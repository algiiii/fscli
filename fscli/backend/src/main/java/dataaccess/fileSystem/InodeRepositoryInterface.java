package dataaccess.fileSystem;

import business.FileSystem.model.Inode;

public interface InodeRepositoryInterface {
    void add(Inode inode);

    Inode get(int id);

    void remove(int id);


}
