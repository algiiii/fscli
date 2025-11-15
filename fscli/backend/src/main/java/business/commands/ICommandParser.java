package business.commands;

import java.util.List;

public interface ICommandParser {
    List<String> tokenize(String entireCommand);
}
