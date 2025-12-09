package ch.supsi.fscli.frontend;

import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Injector;

public class InjectorProvider {

    private static Injector injector;

    private InjectorProvider() {
    }

    public static Injector getInjector() {
        if (injector == null) {
            injector = Guice.createInjector(new FSModule(), new AppModule());
        }
        return injector;
    }

    public static <T> T get(Class<T> clazz) {
        return getInjector().getInstance(clazz);
    }
}

