package application.interpreter;

import business.FileSystem.FSModule;
import business.commands.CommandParser;
import business.commands.ICommandParser;
import business.interpreter.CommandLineInterpreter;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import exceptions.CommandNotFoundException;

import java.util.List;

@Singleton
public class CommandLineInterpreterApplicationInterface {

    private final CommandLineInterpreter interpreter;
    private final ICommandParser commandParser;

    @Inject
    public CommandLineInterpreterApplicationInterface(CommandLineInterpreter interpreter, ICommandParser commandParser) {
        this.interpreter = interpreter;
        this.commandParser = commandParser;
    }

    public void execute(String entireCommand) {
        List<String> tokens = commandParser.tokenize(entireCommand);
        if (tokens.isEmpty()) return;

        String command = tokens.get(0);
        List<String> args = tokens.subList(1, tokens.size());

        try {
            interpreter.execute(command, args);
        } catch (CommandNotFoundException e) {
            System.out.println("Comando non trovato");
        }
    }
}
