package business.serialization;

import business.FileSystem.dto.FSObjectDTO;
import business.FileSystem.dto.FileSystemDTO;
import business.FileSystem.dto.InodeDTO;
import business.FileSystem.model.FSObject;
import business.FileSystem.model.Inode;
import com.google.inject.ImplementedBy;

import java.util.Map;

@ImplementedBy(FileSystemMapper.class)
public interface FileSystemMapperInterface {
    FileSystemDTO toFileSystemDTO(int rootId, int cwd, Map<Integer, Inode> inodes, Map<Integer, FSObject> dataStore);

    Map<Integer, FSObject> toModelDataStore(Map<Integer, FSObjectDTO> dtos);

    Map<Integer, Inode> toModelInodes(Map<Integer, InodeDTO> dtos);
}
