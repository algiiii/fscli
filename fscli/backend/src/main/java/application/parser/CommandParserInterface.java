package application.parser;

import java.util.List;

public interface CommandParserInterface {

    List<String> parse(String rawInput);
}
