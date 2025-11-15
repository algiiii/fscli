package business.commands;

import business.commands.commandpool.*;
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
        loadCommands();
    }

    /**
     * Temporary method to load the commands map
     */
    private void loadCommands() {
        commands.put("cd", new CdCommand());
        commands.put("clear", new ClearCommand());
        commands.put("help", new HelpCommand());
        commands.put("ln", new LnCommand());
        commands.put("ls", new LsCommand());
        commands.put("mv", new MvCommand());
        commands.put("pwd", new PwdCommand());
        commands.put("rm", new RmCommand());
        commands.put("rmdir", new RmdirCommand());
        commands.put("touch", new TouchCommand());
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
