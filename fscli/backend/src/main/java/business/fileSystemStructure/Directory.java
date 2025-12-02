package business.fileSystemStructure;

import java.util.*;

public class Directory extends FSObject {
    List<DirectoryEntry> entries;

    public Directory(String name) {
        super(name);
        entries = new ArrayList<>();
    }

    public void addNewEntry(String name, int id) {
        entries.add(new DirectoryEntry(id, name));
    }

    public void removeEntry(String name) {
        entries.removeIf(c -> c.name().equals(name));
    }


    //metodo usato per poter cercare L'inode in inode table nel file system
    public int getIdByName(String name) {
        for (DirectoryEntry c : entries) {

            if (c.name().equals(name))
                return c.inodeId();

        }
        //TODO ricordarsi che se id <0 errore
        return -1;
    }

    public DirectoryEntry getEntryByName(String name) {
        for (DirectoryEntry d : entries)
            if (d.name().equals(name))
                return d;

        return null;
    }

}


