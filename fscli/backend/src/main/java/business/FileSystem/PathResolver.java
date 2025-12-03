package business.FileSystem;

import business.FileSystem.model.*;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.Map;
import java.util.StringTokenizer;

@Singleton
public class PathResolver implements PathResolverService {
    private final InodeRepositoryInterface inodeTable;
    private final DataStoreInterface dataStore;
    private int rootInodeId;

    @Inject
    public PathResolver(final InodeRepositoryInterface inodeTable, final DataStoreInterface dataStore) {
        this.inodeTable = inodeTable;
        this.dataStore = dataStore;


    }

    @Override
    public void setRootInodeId(int rootInodeId) {
        this.rootInodeId = rootInodeId;
    }

    @Override
    public Inode resolvePath(String path, int startingInodeId) {
        if (path.startsWith("/")) {
            return resolveAbsolutePath(path);
        }

        return resolveRelativePath(path, startingInodeId);
    }

    private Inode resolveRelativePath(String path, int startingInodeId) {

        String normalized = normalizePath(path);
        StringTokenizer tokenizer = new StringTokenizer(normalized, "/");

        int currentInodeId = startingInodeId;

        while (tokenizer.hasMoreTokens()) {
            String component = tokenizer.nextToken();

            currentInodeId = resolvePathComponent(currentInodeId, component);

            if (currentInodeId == -1) {
                return null;

            }
        }

        return inodeTable.get(currentInodeId);
    }


    private Inode resolveAbsolutePath(String path) {
        if (path.equals("/"))
            return inodeTable.get(rootInodeId);

        String normalizedPath = normalizePath(path);
        StringTokenizer tokenizer = new StringTokenizer(normalizedPath, "/");

        int currentINodeId = rootInodeId;

        while (tokenizer.hasMoreTokens()) {
            String c = tokenizer.nextToken();

            currentINodeId = resolvePathComponent(currentINodeId, c);

            if (currentINodeId == -1) {
                // TODO deve lanciare eccezione
                return null;
            }
        }

        return inodeTable.get(currentINodeId);
    }

    private int resolvePathComponent(int currentInodeId, String component) {
        Inode currentInode = inodeTable.get(currentInodeId);
        if (currentInode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("Non è una directory");
        }

        Directory directory = (Directory) dataStore.get(currentInodeId);
        if (directory == null) {
            throw new RuntimeException("Directory inesistente,PathResolver");
        }

        // "." resta nella directory corrente
        if (component.equals(".")) {
            return currentInodeId;
        }

        // ".." → vai alla parent directory
        if (component.equals("..")) {
            DirectoryEntry parentEntry = directory.getEntryByName("..");
            if (parentEntry == null) {
                return -1; // root o errore
            }
            //returno l'id del parent
            return parentEntry.inodeId();
        }

        // Nome normale
        DirectoryEntry entry = directory.getEntryByName(component);
        if (entry == null) {
            return -1; // componente non trovato
        }

        return entry.inodeId();
    }


    private String normalizePath(String path) {
        if (path == null || path.isEmpty())
            return "";
        //rimuove slash multipli
        String normalized = path.replaceAll("/+", "/");
        //rimuove slash finale tranne se è root
        if (normalized.length() > 1 && normalized.endsWith("/"))
            normalized = normalized.substring(0, normalized.length() - 1);
        return normalized;
    }

    @Override
    public Inode resolveOrThrow(String path, int cwd) {
        Inode inode = resolvePath(path, cwd);
        if (inode == null) {
            throw new RuntimeException("Percorso non trovato : " + path);
        }
        if (inode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("Cerchi di creare in non in una directory " + path);
        }
        return inode;
    }


}

