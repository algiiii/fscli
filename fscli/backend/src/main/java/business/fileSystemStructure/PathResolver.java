package business.fileSystemStructure;

import java.util.Map;
import java.util.StringTokenizer;

public class PathResolver {
    private final InodeTable inodeTable;
    private final Map<Integer, FSObject> dataStore;
    private final int rootInodeId;

    public PathResolver(final InodeTable inodeTable, final Map<Integer, FSObject> dataStore, final int rootInodeId) {
        this.inodeTable = inodeTable;
        this.dataStore = dataStore;
        this.rootInodeId = rootInodeId;

    }

    public INode resolvePath(String path, int startingInodeId) {
        if (!path.startsWith("/")) {
            return resolveRelativePath(path, startingInodeId);
        }

        return resolveAbsolutePath(path);
    }

    private INode resolveRelativePath(String path, int startingInodeId) {

        String normalized = normalizePath(path);
        StringTokenizer tokenizer = new StringTokenizer(normalized, "/");

        int currentInodeId = startingInodeId;

        while (tokenizer.hasMoreTokens()) {
            String component = tokenizer.nextToken();

            currentInodeId = resolvePathComponent(currentInodeId, component);

            if (currentInodeId == -1) {
                throw new RuntimeException("Percorso relativo non valido: componente '" + component + "'");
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
            //TODO deve dare eccezione
            return -1;
        }
        Directory directory = (Directory) dataStore.get(currentInodeId);
        DirectoryEntry entry = null;
        if (component.equals("."))
            return currentInodeId;
        else if (component.equals("..")) {
            entry = directory.getEntryByName(component);
        } else
            entry = directory.getEntryByName(component);
        if (entry == null)
            return -1;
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


}

