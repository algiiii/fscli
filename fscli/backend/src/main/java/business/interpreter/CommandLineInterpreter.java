package business.interpreter;

import business.commands.CommandRepository;
import business.commands.commandpool.ICommand;
import exceptions.CommandNotFoundException;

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

    public void execute(String key) {

        ICommand c = null;
        try {
            c = repo.getCommand(key);
            c.execute();
        } catch (CommandNotFoundException e) {
            //something clever to do with this exception
        }
    }
}
