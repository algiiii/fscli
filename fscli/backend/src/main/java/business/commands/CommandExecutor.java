package business.commands;

import business.commands.commandpool.ICommand;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.CommandNotFoundException;
import exceptions.FSException;
import exceptions.FSExceptionWrapper;

import java.util.List;

@Singleton
public class CommandExecutor implements CommandExecutorInterface {
    private final ICommandRepository repository;

    @Inject
    public CommandExecutor(ICommandRepository repository) {
        this.repository = repository;
    }

    // qui mi arrivano gli arogmenti risolti, quindi il comando, le opzioni etc, non mi
    @Override
    public String execute(List<String> argouments) throws FSException, CommandNotFoundException {
        String commandName = argouments.get(0);

        List<String> args = argouments.subList(1, argouments.size());

        ICommand command;
        CommandArguments commandArguments = new CommandArguments(args);

        if (!repository.hasCommand(commandName))
            throw new CommandNotFoundException();

        command = repository.getCommand(commandName);
        if (commandArguments.isHelp())
            return command.getHelp();
        command.validateArgs(commandArguments);

        return command.execute(commandArguments);

    }
}
