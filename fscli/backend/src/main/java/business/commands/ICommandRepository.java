package business.commands;

import business.commands.commandpool.ICommand;
import com.google.inject.ImplementedBy;
import exceptions.CommandNotFoundException;

@ImplementedBy(CommandRepository.class)
public interface ICommandRepository {
    ICommand getCommand(String key) throws CommandNotFoundException;

    boolean hasCommand(String command);
}
