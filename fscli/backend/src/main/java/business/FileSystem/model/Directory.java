package business.FileSystem.model;

import java.util.*;

public class Directory extends FSObject {
    List<DirectoryEntry> entries;

    public Directory(String name) {
        super(name);
        entries = new ArrayList<>();
    }

    @Override
    public <T> T accept(FsVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public void addNewEntry(String name, int id) {
        entries.add(new DirectoryEntry(id, name));
    }

    public void removeEntry(String name) {
        entries.removeIf(c -> c.name().equals(name));
    }


    public DirectoryEntry getEntryByName(String name) {
        for (DirectoryEntry d : entries)
            if (d.name().equals(name))
                return d;

        return null;
    }

    public List<DirectoryEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

}


