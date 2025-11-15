package business.commands;

import business.commands.commandpool.LsCommand;
import exceptions.CommandNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class CommandRepository {
    private static CommandRepository myself;

    private final Map<String, ICommand> commands;

    public static CommandRepository getInstance() {
        if (myself == null) {
            myself = new CommandRepository();
        }
        return myself;
    }

    private CommandRepository() {
        this.commands = new HashMap<>();
    }

    public boolean addCommand(String key, ICommand command) {
        if (commands.containsKey(key)) {
            return false;
        }

        commands.put(key, command);
        return true;
    }

    public boolean removeCommand(String key) {
        return commands.remove(key) != null;
    }

    public ICommand getCommand(String key) throws CommandNotFoundException {
        ICommand result = commands.get(key);
        if (result == null)
            throw new CommandNotFoundException();
        return result;
    }
}
