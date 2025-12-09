package business.FileSystem;

import business.FileSystem.model.*;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
import exceptions.FileNotFoundException;
import exceptions.NotADirectoryException;
import exceptions.PathNotFoundException;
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
    public String getParentPath(String path) {
        if (path == null || path.isEmpty()) {
            return ".";
        }
        // Normalizzo eventuali slash finali
        path = path.replaceAll("/$", "");
        // Se il path non contiene '/' → parent = cwd (.)
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash == -1) {
            return "."; // la directory corrente
        }
        // Se il path è della forma "/nome" → parent = root "/"
        if (lastSlash == 0) {
            return "/";
        }
        // Altrimenti prendo la parte prima dell’ultimo slash
        return path.substring(0, lastSlash);
    }

    @Override
    public String getFileName(String path) {

        int tmp = path.lastIndexOf('/');
        return path.substring(tmp + 1);

    }

    @Override
    public String[] splitFileName(String fileName) {
        String[] split;
        split = fileName.split("\\.");
        return split;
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


            try {
                currentInodeId = resolvePathComponent(currentInodeId, component);
            } catch (FSException e) {
                //log service --> mostra errore
                return null;
            }
            /*
            if (currentInodeId == -1) {
                return null;
                // throw new RuntimeException("non esiste l'inode");

            }
             */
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

            try {
                currentINodeId = resolvePathComponent(currentINodeId, c);
            } catch (FSException e) {
                //log service --> mostra errore
                return null;
            }
            /*
            if (currentINodeId == -1) {
                return null;
            }
            */

        }

        return inodeTable.get(currentINodeId);
    }

    private int resolvePathComponent(int currentInodeId, String component) throws FSException {
        Inode currentInode = inodeTable.get(currentInodeId);
        if (currentInode.getType() != FSType.DIRECTORY) {
            throw new NotADirectoryException("Non è una directory");
        }

        Directory directory = (Directory) dataStore.get(currentInodeId);
        if (directory == null) {
            throw new PathNotFoundException("Directory inesistente,PathResolver");
        }

        // "." resta nella directory corrente
        if (component.equals(".")) {
            return currentInodeId;
        }

        // ".."  ->  vai alla parent directory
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
            throw new FileNotFoundException("File not found"); // componente non trovato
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
    public Inode resolveOrThrow(String path, int cwd) throws PathNotFoundException {
        Inode inode = resolvePath(path, cwd);
        if (inode == null) {
            throw new PathNotFoundException("Percorso non trovato : " + path);
        }
        return inode;
    }


}

