package application.interpreter;

import business.commands.CommandParser;
import business.commands.CommandRepository;
import business.commands.ICommandParser;
import business.commands.commandpool.ICommand;
import business.interpreter.CommandLineInterpreter;
import exceptions.CommandNotFoundException;

import java.util.List;

public class CommandLineInterpreterApplicationInterface {

    public static CommandLineInterpreterApplicationInterface myself;

    private final CommandLineInterpreter interpreter = CommandLineInterpreter.getInstance();

    private final ICommandParser parser = CommandParser.getInstance();

    private final CommandRepository repo = CommandRepository.getInstance();

    public static CommandLineInterpreterApplicationInterface getInstance() {
        if (myself == null)
            myself = new CommandLineInterpreterApplicationInterface();
        return myself;
    }

    public void execute(String entireCommand) {
        //asking parser to split the command
        List<String> tokens = parser.tokenize(entireCommand);
        if (tokens.isEmpty()) return;

        //separating first part with the rest
        String command = tokens.get(0);
        List<String> args = tokens.subList(1, tokens.size());

        //getting actual command from repo
        try {
            ICommand c = repo.getCommand(command);
            c.execute(args);
        } catch (CommandNotFoundException e) {
            //TODO refactor usando l'observer così che "comando non trovato" venga stampato nel feedback/output
            System.out.println("Comando non trovato");
        }
    }
}
