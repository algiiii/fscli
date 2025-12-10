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

    private final List<ErrorObserver> observers = new ArrayList<>();

    @Inject
    public Interpreter(CommandParserInterface parser, WildCardExpanderInterface wildCard, CommandExecutorInterface excutor) {
        this.parser = parser;
        this.wildCard = wildCard;
        this.executor = excutor;
    }

    @Override
    public void exectuteRequest(String rawCommand) {
        List<String> rawTokens = parser.parse(rawCommand);
        //TODO capire come gestire se vuoto
        try {
            List<String> readyTokens = new ArrayList<>(wildCard.expand(rawTokens));

            executor.execute(readyTokens);
        } catch (FSException | CommandNotFoundException e) {
            System.out.println(e.getMessage());
        }

    }

    @Override
    public void addErrorObserver(ErrorObserver observer) {
        this.observers.add(observer);

    }

    private void notifyObserver(String message) {
        for (ErrorObserver e : observers)
            e.onError(message);
    }
}
