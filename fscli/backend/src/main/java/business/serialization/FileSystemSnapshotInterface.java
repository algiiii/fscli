package business.serialization;

import business.FileSystem.dto.FileSystemDTO;
import com.google.inject.ImplementedBy;

@ImplementedBy(FileSystemSnapshot.class)
public interface FileSystemSnapshotInterface {
    FileSystemDTO createSnapshot();

    void restoreSnapshot(FileSystemDTO dto);

    void resetToEmpty();
}
