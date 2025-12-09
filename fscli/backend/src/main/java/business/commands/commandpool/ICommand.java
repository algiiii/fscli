package business.commands.commandpool;


import business.FileSystem.FSModule;
import business.FileSystem.FileSystem;
import business.FileSystem.FileSystemService;
import business.commands.CommandArguments;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public abstract class ICommand {
    @Inject
    protected FileSystemService fs;


    public abstract void execute(CommandArguments arguments);
}
