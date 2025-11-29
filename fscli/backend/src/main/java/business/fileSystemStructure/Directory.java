package business.fileSystemStructure;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Directory extends FSObject {
    private final Map<String, DirectoryEntry> entries;


    public Directory(String name) {
        super(name, FSType.DIRECTORY);
        entries = new HashMap<>();
        entries.put(".", new DirectoryEntry(".", getInodeId()));
    }

    public void addEntry(String name, int inodeId) {
        entries.put(name, new DirectoryEntry(name, inodeId));
    }

    public void removeEntry(String name) {
        entries.remove(name);
    }

    public DirectoryEntry getEntry(String name) {
        return entries.get(name);

    }

    public int getInodeIdByname(String name) {
        DirectoryEntry tmp = entries.get(name);
        return tmp.getId();
    }

    public Map<String, DirectoryEntry> getEntries() {
        return Collections.unmodifiableMap(entries);
    }

}


