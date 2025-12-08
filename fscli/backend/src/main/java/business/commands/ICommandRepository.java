package business.commands;

import business.commands.commandpool.ICommand;
import exceptions.CommandNotFoundException;

public interface ICommandRepository {
    ICommand getCommand(String key) throws CommandNotFoundException;

    boolean hasCommand(String command);
}
