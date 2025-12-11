package ch.supsi.fscli.frontend.model;

import application.interpreter.InterpreterInterface;
import application.persistence.FileSystemPersistenceInterface;
import business.FileSystem.FSModule;
import ch.supsi.fscli.frontend.FrontendModule;
import com.google.inject.Guice;
import com.google.inject.Injector;

/**
 * Central application context that exposes a single Guice injector
 * shared by the whole frontend. This keeps backend bindings (FSModule)
 * and frontend bindings (FrontendModule) aligned.
 */
public class ApplicationContext {
    private static final Injector injector = Guice.createInjector(new FSModule(), new FrontendModule());

    /**
     * Gets the shared Guice injector.
     *
     * @return the Guice injector
     */
    public static Injector getInjector() {
        return injector;
    }

    /**
     * Gets the interpreter for command execution.
     *
     * @return the interpreter interface
     */
    public static InterpreterInterface getInterpreter() {
        return injector.getInstance(InterpreterInterface.class);
    }

    /**
     * Gets the filesystem persistence service.
     *
     * @return the filesystem persistence interface
     */
    public static FileSystemPersistenceInterface getPersistence() {
        return injector.getInstance(FileSystemPersistenceInterface.class);
    }
}
