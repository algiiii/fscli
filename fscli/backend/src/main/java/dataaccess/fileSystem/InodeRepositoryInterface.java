package dataaccess.fileSystem;

import business.FileSystem.model.Inode;
import com.google.inject.ImplementedBy;

import java.util.Map;

@ImplementedBy(InodeRepository.class)
public interface InodeRepositoryInterface {
    void add(Inode inode);

    Inode get(int id);

    void remove(int id);

    Map<Integer, Inode> getAll();

    void clear();
}
