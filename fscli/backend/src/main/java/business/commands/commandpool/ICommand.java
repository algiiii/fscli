package business.commands.commandpool;


import business.FileSystem.FileSystemService;
import business.commands.CommandArguments;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.FSException;

@Singleton
public abstract class ICommand {
    @Inject
    protected FileSystemService fs;


    public abstract String execute(CommandArguments arguments) throws FSException;

    public abstract String getHelp();
}
