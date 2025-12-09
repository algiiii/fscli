package application.parser;

import com.google.inject.ImplementedBy;

import java.util.List;

@ImplementedBy(CommandParser.class)
public interface CommandParserInterface {

    List<String> parse(String rawInput);
}
