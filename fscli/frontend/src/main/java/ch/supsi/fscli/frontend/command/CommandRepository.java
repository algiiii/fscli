package ch.supsi.fscli.frontend.command;

import ch.supsi.fscli.frontend.command.commands.LsCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandRepository {
    private static CommandRepository myself;

    private final Map<String, ICommand> commands = new HashMap<>();

    public static CommandRepository getInstance() {
        if (myself == null) {
            myself = new CommandRepository();
        }
        return myself;
    }

    private CommandRepository() {
        //inserting all the bindings commandKey - executableCommand
        commands.put("ls", new LsCommand());
    }
}
