package business.fileSystemStructure;

import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import com.google.inject.TypeLiteral;

import java.util.HashMap;
import java.util.Map;

public class FSModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(InodeTable.class).in(Scopes.SINGLETON);

        bind(new TypeLiteral<Map<Integer, FSObject>>() {
        }).toInstance(new HashMap<>());


        bind(PathResolver.class).in(Scopes.SINGLETON);
        bind(FileSystem.class).in(Scopes.SINGLETON);

    }
}
