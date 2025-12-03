package business.FileSystem;

import business.FileSystem.model.FSObject;
import business.FileSystem.model.InodeTable;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import com.google.inject.TypeLiteral;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepository;
import dataaccess.fileSystem.InodeRepositoryInterface;

import java.util.HashMap;
import java.util.Map;

public class FSModule extends AbstractModule {
    @Override
    protected void configure() {

        bind(InodeRepositoryInterface.class)
                .to(InodeRepository.class)
                .in(Scopes.SINGLETON);

        bind(DataStoreInterface.class)
                .to(DataStore.class)
                .in(Scopes.SINGLETON);

        bind(PathResolverService.class)
                .to(PathResolver.class)
                .in(Scopes.SINGLETON);

        bind(FileSystemService.class)
                .to(FileSystem.class)
                .in(Scopes.SINGLETON);

        // Questo è fondamentale: bind esplicito della mappa
        bind(new TypeLiteral<Map<Integer, FSObject>>() {
        })
                .toInstance(new HashMap<>());
    }
}
