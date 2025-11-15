package application.interpreter;

import business.commands.CommandParser;
import business.commands.ICommandParser;
import business.interpreter.CommandLineInterpreter;

import java.util.List;

public class CommandLineInterpreterApplicationInterface {

    public static CommandLineInterpreterApplicationInterface myself;

    private final CommandLineInterpreter interpreter = CommandLineInterpreter.getInstance();

    private final ICommandParser parser = CommandParser.getInstance();

    public static CommandLineInterpreterApplicationInterface getInstance() {
        if (myself == null)
            myself = new CommandLineInterpreterApplicationInterface();
        return myself;
    }

    //poi diventerà parse ed execute separato
    //così da avere SOC
    public void parse(String entireCommand) {
        List<String> splittedInput = parser.tokenize(entireCommand);
        System.out.println(splittedInput);
    }
}
