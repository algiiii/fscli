package dataaccess.fileSystem;

import business.FileSystem.model.FSObject;

public interface DataStoreInterface {
    void add(int inodeId, FSObject obj);

    FSObject get(int inodeId);

    void remove(int inodeId);

    String getNameByInodeId(int inode);
}
