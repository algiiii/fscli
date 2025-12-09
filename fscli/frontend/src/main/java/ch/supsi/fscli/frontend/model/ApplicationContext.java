package ch.supsi.fscli.frontend.model;

import application.interpreter.InterpreterInterface;
import application.persistence.FileSystemPersistenceInterface;
import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Injector;

/**
 * Singleton application context that holds the shared Guice injector.
 * Ensures all components work with the same FileSystem instance.
 */
public class ApplicationContext {

    private static ApplicationContext instance;
    private final Injector injector;

    private ApplicationContext() {
        this.injector = Guice.createInjector(new FSModule());
    }

    public static ApplicationContext getInstance() {
        if (instance == null) {
            instance = new ApplicationContext();
        }
        return instance;
    }

    /**
     * Gets the shared Guice injector.
     *
     * @return the Guice injector
     */
    public Injector getInjector() {
        return injector;
    }

    /**
     * Gets the interpreter for command execution.
     *
     * @return the interpreter interface
     */
    public InterpreterInterface getInterpreter() {
        return injector.getInstance(InterpreterInterface.class);
    }

    /**
     * Gets the filesystem persistence service.
     *
     * @return the filesystem persistence interface
     */
    public FileSystemPersistenceInterface getPersistence() {
        return injector.getInstance(FileSystemPersistenceInterface.class);
    }
}

