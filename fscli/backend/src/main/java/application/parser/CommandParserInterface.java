package application.parser;

import application.persistence.FileSystemPersistence;
import com.google.inject.ImplementedBy;
import exceptions.FSException;
import exceptions.ShellSyntaxException;

import java.util.List;

@ImplementedBy(CommandParser.class)
public interface CommandParserInterface {

    List<String> parse(String rawInput) throws FSException;
}
