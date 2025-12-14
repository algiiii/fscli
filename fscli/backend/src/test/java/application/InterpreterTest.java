package application;

import application.interpreter.Interpreter;
import application.parser.CommandParserInterface;
import application.wildCards.WildCardExpanderInterface;
import business.commands.CommandExecutorInterface;
import exceptions.CommandNotFoundException;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Interpreter Tests")
class InterpreterTest {

    @Mock
    private CommandParserInterface parser;

    @Mock
    private WildCardExpanderInterface wildCard;

    @Mock
    private CommandExecutorInterface executor;

    @InjectMocks
    private Interpreter interpreter;

    @Test
    @DisplayName("executeRequest processes simple command successfully")
    void executeRequest_processesSimpleCommand() throws FSException, CommandNotFoundException {
        String rawCommand = "ls";
        List<String> parsedTokens = Collections.singletonList("ls");
        List<String> expandedTokens = Collections.singletonList("ls");
        String expectedOutput = "file1.txt\nfile2.txt";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
        verify(parser).parse(rawCommand);
        verify(wildCard).expand(parsedTokens);
        verify(executor).execute(expandedTokens);
    }

    @Test
    @DisplayName("executeRequest processes command with arguments")
    void executeRequest_processesCommandWithArguments() throws FSException, CommandNotFoundException {
        String rawCommand = "mkdir test_folder";
        List<String> parsedTokens = Arrays.asList("mkdir", "test_folder");
        List<String> expandedTokens = Arrays.asList("mkdir", "test_folder");
        String expectedOutput = "";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
    }

    @Test
    @DisplayName("executeRequest expands wildcards correctly")
    void executeRequest_expandsWildcards() throws FSException, CommandNotFoundException {
        String rawCommand = "ls *.txt";
        List<String> parsedTokens = Arrays.asList("ls", "*.txt");
        List<String> expandedTokens = Arrays.asList("ls", "file1.txt", "file2.txt");
        String expectedOutput = "file1.txt\nfile2.txt";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
        verify(wildCard).expand(parsedTokens);
    }

    @Test
    @DisplayName("executeRequest returns error message on FSException")
    void executeRequest_returnsErrorMessageOnFSException() throws FSException, CommandNotFoundException {
        String rawCommand = "cd nonexistent";
        String errorMessage = "Directory not found: nonexistent";

        when(parser.parse(rawCommand)).thenThrow(new InvalidCommandArgumentException(errorMessage));

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(errorMessage, result);
    }

    @Test
    @DisplayName("executeRequest returns error message on CommandNotFoundException")
    void executeRequest_returnsErrorMessageOnCommandNotFoundException() throws FSException, CommandNotFoundException {
        String rawCommand = "unknowncmd";
        List<String> parsedTokens = Collections.singletonList("unknowncmd");
        List<String> expandedTokens = Collections.singletonList("unknowncmd");

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenThrow(new CommandNotFoundException());

        String result = interpreter.executeRequest(rawCommand);

        assertEquals("fscli: command not found\n", result);
    }

    @Test
    @DisplayName("executeRequest handles quoted arguments")
    void executeRequest_handlesQuotedArguments() throws FSException, CommandNotFoundException {
        String rawCommand = "mkdir \"my folder\"";
        List<String> parsedTokens = Arrays.asList("mkdir", "my folder");
        List<String> expandedTokens = Arrays.asList("mkdir", "my folder");
        String expectedOutput = "";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
    }

    @Test
    @DisplayName("executeRequest handles clear command")
    void executeRequest_handlesClearCommand() throws FSException, CommandNotFoundException {
        String rawCommand = "clear";
        List<String> parsedTokens = Collections.singletonList("clear");
        List<String> expandedTokens = Collections.singletonList("clear");
        String expectedOutput = "__CLEAR__";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
    }

    @Test
    @DisplayName("executeRequest handles empty result")
    void executeRequest_handlesEmptyResult() throws FSException, CommandNotFoundException {
        String rawCommand = "pwd";
        List<String> parsedTokens = Collections.singletonList("pwd");
        List<String> expandedTokens = Collections.singletonList("pwd");
        String expectedOutput = "/home/user";

        when(parser.parse(rawCommand)).thenReturn(parsedTokens);
        when(wildCard.expand(parsedTokens)).thenReturn(expandedTokens);
        when(executor.execute(expandedTokens)).thenReturn(expectedOutput);

        String result = interpreter.executeRequest(rawCommand);

        assertEquals(expectedOutput, result);
    }
}
