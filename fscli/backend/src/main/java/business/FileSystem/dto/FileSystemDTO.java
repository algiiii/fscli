package business.FileSystem.dto;

import java.util.HashMap;
import java.util.Map;

public class FileSystemDTO {
    private int rootInodeId;
    private int currentWorkingDirectory;
    private int nextInodeId;
    private Map<Integer, InodeDTO> inodes;
    private Map<Integer, FSObjectDTO> dataStore;

    public FileSystemDTO() {
        this.inodes = new HashMap<>();
        this.dataStore = new HashMap<>();
    }

    public FileSystemDTO(int rootInodeId, int currentWorkingDirectory, int nextInodeId,
                         Map<Integer, InodeDTO> inodes, Map<Integer, FSObjectDTO> dataStore) {
        this.rootInodeId = rootInodeId;
        this.currentWorkingDirectory = currentWorkingDirectory;
        this.nextInodeId = nextInodeId;
        this.inodes = inodes != null ? inodes : new HashMap<>();
        this.dataStore = dataStore != null ? dataStore : new HashMap<>();
    }

    public int getRootInodeId() {
        return rootInodeId;
    }

    public void setRootInodeId(int rootInodeId) {
        this.rootInodeId = rootInodeId;
    }

    public int getCurrentWorkingDirectory() {
        return currentWorkingDirectory;
    }

    public void setCurrentWorkingDirectory(int currentWorkingDirectory) {
        this.currentWorkingDirectory = currentWorkingDirectory;
    }

    public int getNextInodeId() {
        return nextInodeId;
    }

    public void setNextInodeId(int nextInodeId) {
        this.nextInodeId = nextInodeId;
    }

    public Map<Integer, InodeDTO> getInodes() {
        return inodes;
    }

    public void setInodes(Map<Integer, InodeDTO> inodes) {
        this.inodes = inodes;
    }

    public Map<Integer, FSObjectDTO> getDataStore() {
        return dataStore;
    }

    public void setDataStore(Map<Integer, FSObjectDTO> dataStore) {
        this.dataStore = dataStore;
    }
}

