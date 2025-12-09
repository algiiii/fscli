package business.commands;

import business.commands.commandpool.ICommand;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.CommandNotFoundException;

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
    public void execute(List<String> argouments) {
        String commandName = argouments.get(0);
        ICommand command;

        List<String> args = argouments.subList(1, argouments.size());

        if (!repository.hasCommand(commandName))
            throw new RuntimeException("comando non esiste");

        try {
            command = repository.getCommand(commandName);

            CommandArguments commandArguments = new CommandArguments(argouments);
            command.execute(commandArguments);
        } catch (CommandNotFoundException e) {
            //Capire cosa mettere

        }


    }
}
