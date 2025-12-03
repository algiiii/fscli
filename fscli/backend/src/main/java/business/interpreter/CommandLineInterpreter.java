package business.interpreter;

import business.commands.CommandRepository;
import business.commands.commandpool.ICommand;
import exceptions.CommandNotFoundException;

import java.util.List;

public class CommandLineInterpreter {
    public static CommandLineInterpreter myself;

    private CommandRepository repo;

    public static CommandLineInterpreter getInstance() {
        if (myself == null) {
            myself = new CommandLineInterpreter();
        }
        return myself;
    }

    private CommandLineInterpreter() {
        this.repo = CommandRepository.getInstance();
    }

    public void execute(String key, List<String> args) throws CommandNotFoundException {

        ICommand c = null;
        c = repo.getCommand(key);
        c.execute(args);
    }
}
