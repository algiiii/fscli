package application.wildCards;

import business.FileSystem.DirectoryInspector;
import business.FileSystem.DirectoryInspectorInterface;
import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContext;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import exceptions.FSException;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Singleton
public class WildCardExpander implements WildCardExpanderInterface {


    private final PathResolverService pathResolver;
    private final FileSystemContextInterface context;
    private final DirectoryInspectorInterface directoryInspector;

    @Inject
    public WildCardExpander(PathResolverService pathResolver, FileSystemContextInterface context, DirectoryInspectorInterface directoryInspector) {
        this.pathResolver = pathResolver;
        this.context = context;
        this.directoryInspector = directoryInspector;

    }


    public List<String> expand(List<String> tokens) throws FSException {

        List<String> finalList = new ArrayList<>();

        for (String t : tokens) {

            if (!containsWildcard(t)) {
                finalList.add(t);
            } else {
                finalList.addAll(expandGlob(t));
            }


        }
        return finalList;
    }


    private boolean containsWildcard(String s) {
        return s.contains("*");
    }

    private List<String> expandGlob(String rawPath) throws FSException {

        String parent = pathResolver.getParentPath(rawPath);
        String pattern = pathResolver.getFileName(rawPath);

        Inode parentInode = pathResolver.resolvePath(parent, context.getCwd());

        if (parentInode == null || parentInode.getType() != FSType.DIRECTORY) {
            return List.of(rawPath);
        }


        List<String> names = directoryInspector.getFileName(parent);


        Pattern regex = Pattern.compile(globToRegex(pattern));

        List<String> results = new ArrayList<>();
        for (String name : names) {
            if (name.equals(".") || name.equals("..")) {
                continue;
            }
            if (regex.matcher(name).matches()) {

                if (parent.equals(".")) {
                    results.add(name);
                } else if (parent.equals("/")) {
                    results.add("/" + name);
                } else {
                    results.add(parent + "/" + name);
                }
            }
        }

        return results.isEmpty() ? List.of(rawPath) : results;
    }

    //data in input una stringa, controlla carattere per carattere e la gestice in base alla regex.
    //
    private String globToRegex(String glob) {
        StringBuilder sb = new StringBuilder("^");

        for (char c : glob.toCharArray()) {
            switch (c) {
                case '*':
                    sb.append(".*");
                    break;
                case '.':
                    sb.append("\\.");
                    break;
                case '\\':
                    sb.append("\\\\");
                    break;
                default:
                    if ("+()^${}|[]?".indexOf(c) != -1) {
                        sb.append("\\").append(c);
                    } else {
                        sb.append(c);
                    }
            }
        }

        sb.append("$");
        return sb.toString();
    }
}
