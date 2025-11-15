package business.commands;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandParser implements ICommandParser {

    private static CommandParser myself;

    public static CommandParser getInstance() {
        if (myself == null)
            myself = new CommandParser();
        return myself;
    }

    @Override
    public List<String> tokenize(String entireCommand) {
        //da dividere in più parti
        List<String> result = new ArrayList<>();

        String[] divided = entireCommand.split(" ");

        //TODO smt clever with the tokens

        return Arrays.asList(divided);
    }
}
