package business.fileSystemStructure;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.Map;
import java.util.StringTokenizer;

@Singleton
public class PathResolver {
    private final InodeTable inodeTable;
    private final Map<Integer, FSObject> dataStore;
    private int rootInodeId;

    @Inject
    public PathResolver(final InodeTable inodeTable, final Map<Integer, FSObject> dataStore) {
        this.inodeTable = inodeTable;
        this.dataStore = dataStore;


    }

    public void setRootInodeId(int rootInodeId) {
        this.rootInodeId = rootInodeId;
    }

    public INode resolvePath(String path, int startingInodeId) {
        if (path.startsWith("/")) {
            return resolveAbsolutePath(path);
        }

        return resolveRelativePath(path, startingInodeId);
    }

    private INode resolveRelativePath(String path, int startingInodeId) {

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

        return inodeTable.getInodeById(currentInodeId);
    }


    private INode resolveAbsolutePath(String path) {
        if (path.equals("/"))
            return inodeTable.getInodeById(rootInodeId);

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

        return inodeTable.getInodeById(currentINodeId);
    }

    private int resolvePathComponent(int currentInodeId, String component) {
        INode currentInode = inodeTable.getInodeById(currentInodeId);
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


    public INode resolveOrThrow(String path, int cwd) {
        INode inode = resolvePath(path, cwd);
        if (inode == null) {
            throw new RuntimeException("Percorso non trovato : " + path);
        }
        if (inode.getType() != FSType.DIRECTORY) {
            throw new RuntimeException("Cerchi di creare in non in una directory " + path);
        }
        return inode;
    }


}

