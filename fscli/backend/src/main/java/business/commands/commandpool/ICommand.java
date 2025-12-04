package business.commands.commandpool;


import business.FileSystem.FSModule;
import business.FileSystem.FileSystem;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;

import java.util.List;

public abstract class ICommand {

    private Injector injector;

    @Inject
    protected FileSystem fs;

    @Inject
    public ICommand(FileSystem fs) {
        this.fs = fs;
    }

    /**
     * Method in common with every file system command
     *
     * @param args: list of additional options sent via command line.
     */
    public abstract void execute(List<String> args);
}
