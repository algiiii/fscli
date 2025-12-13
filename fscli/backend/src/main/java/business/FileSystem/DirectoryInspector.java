package business.FileSystem;

import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import dataaccess.fileSystem.DataStoreInterface;
import exceptions.FSException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Singleton
public class DirectoryInspector implements DirectoryInspectorInterface {
    private final PathResolverService pathResolver;

    private final FileSystemContextInterface context;
    private final DataStoreInterface dataStore;

    @Inject
    public DirectoryInspector(PathResolverService pathResolver, FileSystemContextInterface context, DataStoreInterface dataStore) {
        this.pathResolver = pathResolver;
        this.context = context;
        this.dataStore = dataStore;
    }


    @Override
    public List<String> getFileName(String path) throws FSException {
        Inode inode = pathResolver.resolveOrThrow(path, context.getCwd());

        if (inode == null || inode.getType() != FSType.DIRECTORY) {
            return Collections.emptyList();
        }

        Directory dir = (Directory) dataStore.get(inode.getId());
        if (dir == null) {
            return Collections.emptyList();
        }
// 4. Estrai i nomi
        List<String> names = new ArrayList<>();
        for (DirectoryEntry entry : dir.getEntries()) {
            names.add(entry.name());
        }
        return names;

    }
}
