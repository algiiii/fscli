package business.interpreter;

import business.FileSystem.FSModule;
import business.commands.CommandRepository;
import business.commands.commandpool.ICommand;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import exceptions.CommandNotFoundException;

import java.util.List;

public class CommandLineInterpreter implements ICommandLineInterpreter {
    public static CommandLineInterpreter myself;

    private Injector inject;

    @Inject
    private CommandRepository repo;

    @Inject
    public CommandLineInterpreter(CommandRepository repo) {
        this.repo = repo;
    }


    public void execute(String key, List<String> args) throws CommandNotFoundException {

        ICommand c = null;
        c = repo.getCommand(key);
        c.execute(args);
    }
}
