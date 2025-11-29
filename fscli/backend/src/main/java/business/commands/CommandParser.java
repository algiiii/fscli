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

        //logic of separations delegated to 'application' --> TO BE VERIFIED

        return Arrays.asList(divided);
    }
}
