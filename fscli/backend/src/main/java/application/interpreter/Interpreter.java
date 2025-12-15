package application.interpreter;

import application.parser.CommandParserInterface;
import application.wildCards.WildCardExpanderInterface;
import business.commands.CommandExecutorInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import exceptions.CommandNotFoundException;
import exceptions.FSException;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class Interpreter implements InterpreterInterface {

    private final CommandParserInterface parser;
    private final WildCardExpanderInterface wildCard;
    private final CommandExecutorInterface executor;

    @Inject
    public Interpreter(CommandParserInterface parser, WildCardExpanderInterface wildCard, CommandExecutorInterface executor) {
        this.parser = parser;
        this.wildCard = wildCard;
        this.executor = executor;
    }

    @Override
    public String executeRequest(String rawCommand) {
        try {
            List<String> rawTokens = parser.parse(rawCommand);
            List<String> readyTokens = new ArrayList<>(wildCard.expand(rawTokens));


            return executor.execute(readyTokens);
        } catch (FSException | CommandNotFoundException e) {
            return e.getMessage();
        }


    }

}
