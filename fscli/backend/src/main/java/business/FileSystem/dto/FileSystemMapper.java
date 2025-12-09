package business.FileSystem.dto;

import business.FileSystem.model.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Mapper class to convert between domain models and DTOs for JSON serialization.
 */
public class FileSystemMapper {

    public static InodeDTO toInodeDTO(Inode inode) {
        return new InodeDTO(inode.getId(), inode.getType(), inode.getLinkCount());
    }

    public static DirectoryEntryDTO toDirectoryEntryDTO(DirectoryEntry entry) {
        return new DirectoryEntryDTO(entry.inodeId(), entry.name());
    }

    public static FSObjectDTO toFSObjectDTO(FSObject fsObject) {
        if (fsObject instanceof Directory directory) {
            List<DirectoryEntryDTO> entries = directory.getEntries().stream()
                    .map(FileSystemMapper::toDirectoryEntryDTO)
                    .collect(Collectors.toList());
            return new DirectoryDTO(directory.getName(), entries);
        } else if (fsObject instanceof File file) {
            return new FileDTO(file.getName(), file.getExtension());
        } else if (fsObject instanceof SoftLink softLink) {
            return new SoftLinkDTO(softLink.getName(), softLink.getTargetPath());
        }
        throw new IllegalArgumentException("Unknown FSObject type: " + fsObject.getClass().getName());
    }

    public static FileSystemDTO toFileSystemDTO(
            int rootInodeId,
            int currentWorkingDirectory,
            Map<Integer, Inode> inodes,
            Map<Integer, FSObject> dataStore) {

        Map<Integer, InodeDTO> inodeDTOs = new HashMap<>();
        for (Map.Entry<Integer, Inode> entry : inodes.entrySet()) {
            inodeDTOs.put(entry.getKey(), toInodeDTO(entry.getValue()));
        }

        Map<Integer, FSObjectDTO> dataStoreDTOs = new HashMap<>();
        for (Map.Entry<Integer, FSObject> entry : dataStore.entrySet()) {
            dataStoreDTOs.put(entry.getKey(), toFSObjectDTO(entry.getValue()));
        }

        int nextInodeId = Inode.getGeneralId();

        return new FileSystemDTO(rootInodeId, currentWorkingDirectory, nextInodeId, inodeDTOs, dataStoreDTOs);
    }
}

