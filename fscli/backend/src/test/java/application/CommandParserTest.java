package application;

import application.parser.CommandParser;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;
import exceptions.ShellSyntaxException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("CommandParser Tests")
class CommandParserTest {

    private CommandParser parser;

    @BeforeEach
    void setUp() {
        parser = new CommandParser();
    }

    @Nested
    @DisplayName("Basic Parsing Tests")
    class BasicParsingTests {

        @Test
        @DisplayName("parse simple command without arguments")
        void parse_simpleCommand() throws FSException {
            List<String> result = parser.parse("ls");

            assertEquals(1, result.size());
            assertEquals("ls", result.get(0));
        }

        @Test
        @DisplayName("parse command with single argument")
        void parse_commandWithSingleArgument() throws FSException {
            List<String> result = parser.parse("cd /home");

            assertEquals(2, result.size());
            assertEquals("cd", result.get(0));
            assertEquals("/home", result.get(1));
        }

        @Test
        @DisplayName("parse command with multiple arguments")
        void parse_commandWithMultipleArguments() throws FSException {
            List<String> result = parser.parse("cp file1.txt file2.txt");

            assertEquals(3, result.size());
            assertEquals("cp", result.get(0));
            assertEquals("file1.txt", result.get(1));
            assertEquals("file2.txt", result.get(2));
        }

        @Test
        @DisplayName("parse command with extra whitespace")
        void parse_commandWithExtraWhitespace() throws FSException {
            List<String> result = parser.parse("  mkdir   folder1   folder2  ");

            assertEquals(3, result.size());
            assertEquals("mkdir", result.get(0));
            assertEquals("folder1", result.get(1));
            assertEquals("folder2", result.get(2));
        }
    }

    @Nested
    @DisplayName("Quoted Arguments Tests")
    class QuotedArgumentsTests {

        @Test
        @DisplayName("parse command with double-quoted argument")
        void parse_doubleQuotedArgument() throws FSException {
            List<String> result = parser.parse("mkdir \"my folder\"");

            assertEquals(2, result.size());
            assertEquals("mkdir", result.get(0));
            assertEquals("my folder", result.get(1));
        }

        @Test
        @DisplayName("parse command with single-quoted argument")
        void parse_singleQuotedArgument() throws FSException {
            List<String> result = parser.parse("mkdir 'my folder'");

            assertEquals(2, result.size());
            assertEquals("mkdir", result.get(0));
            assertEquals("my folder", result.get(1));
        }

        @Test
        @DisplayName("parse command with mixed quotes")
        void parse_mixedQuotes() throws FSException {
            List<String> result = parser.parse("echo \"hello\" 'world'");

            assertEquals(3, result.size());
            assertEquals("echo", result.get(0));
            assertEquals("hello", result.get(1));
            assertEquals("world", result.get(2));
        }

        @Test
        @DisplayName("parse empty quoted string")
        void parse_emptyQuotedString() throws FSException {
            List<String> result = parser.parse("echo \"\"");

            assertEquals(2, result.size());
            assertEquals("echo", result.get(0));
            assertEquals("", result.get(1));
        }

        @Test
        @DisplayName("parse quoted argument with spaces")
        void parse_quotedArgumentWithSpaces() throws FSException {
            List<String> result = parser.parse("touch \"file with many spaces.txt\"");

            assertEquals(2, result.size());
            assertEquals("touch", result.get(0));
            assertEquals("file with many spaces.txt", result.get(1));
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("parse throws exception for null input")
        void parse_throwsExceptionForNullInput() {
            assertThrows(InvalidCommandArgumentException.class, () -> parser.parse(null));
        }

        @Test
        @DisplayName("parse throws exception for empty input")
        void parse_throwsExceptionForEmptyInput() {
            assertThrows(InvalidCommandArgumentException.class, () -> parser.parse(""));
        }

        @Test
        @DisplayName("parse throws exception for blank input")
        void parse_throwsExceptionForBlankInput() {
            assertThrows(InvalidCommandArgumentException.class, () -> parser.parse("   "));
        }

        @Test
        @DisplayName("parse throws exception for unmatched double quote")
        void parse_throwsExceptionForUnmatchedDoubleQuote() {
            assertThrows(ShellSyntaxException.class, () -> parser.parse("mkdir \"unclosed"));
        }

        @Test
        @DisplayName("parse throws exception for unmatched single quote")
        void parse_throwsExceptionForUnmatchedSingleQuote() {
            assertThrows(ShellSyntaxException.class, () -> parser.parse("mkdir 'unclosed"));
        }

        @Test
        @DisplayName("parse throws exception for odd number of double quotes")
        void parse_throwsExceptionForOddDoubleQuotes() {
            assertThrows(ShellSyntaxException.class, () -> parser.parse("echo \"a\" \"b"));
        }
    }

    @Nested
    @DisplayName("Special Characters Tests")
    class SpecialCharactersTests {

        @Test
        @DisplayName("parse command with wildcard")
        void parse_commandWithWildcard() throws FSException {
            List<String> result = parser.parse("ls *.txt");

            assertEquals(2, result.size());
            assertEquals("ls", result.get(0));
            assertEquals("*.txt", result.get(1));
        }

        @Test
        @DisplayName("parse command with path separators")
        void parse_commandWithPathSeparators() throws FSException {
            List<String> result = parser.parse("cd /home/user/documents");

            assertEquals(2, result.size());
            assertEquals("cd", result.get(0));
            assertEquals("/home/user/documents", result.get(1));
        }

        @Test
        @DisplayName("parse command with dot paths")
        void parse_commandWithDotPaths() throws FSException {
            List<String> result = parser.parse("cd ..");

            assertEquals(2, result.size());
            assertEquals("cd", result.get(0));
            assertEquals("..", result.get(1));
        }

        @Test
        @DisplayName("parse command with relative path")
        void parse_commandWithRelativePath() throws FSException {
            List<String> result = parser.parse("ls ./folder");

            assertEquals(2, result.size());
            assertEquals("ls", result.get(0));
            assertEquals("./folder", result.get(1));
        }
    }

    @Nested
    @DisplayName("Complex Command Tests")
    class ComplexCommandTests {

        @Test
        @DisplayName("parse command with multiple quoted and unquoted args")
        void parse_multipleQuotedAndUnquotedArgs() throws FSException {
            List<String> result = parser.parse("cp \"source file.txt\" dest.txt");

            assertEquals(3, result.size());
            assertEquals("cp", result.get(0));
            assertEquals("source file.txt", result.get(1));
            assertEquals("dest.txt", result.get(2));
        }

        @Test
        @DisplayName("parse long command")
        void parse_longCommand() throws FSException {
            List<String> result = parser.parse("mv file1 file2 file3 /destination/folder");

            assertEquals(5, result.size());
            assertEquals("mv", result.get(0));
            assertEquals("file1", result.get(1));
            assertEquals("file2", result.get(2));
            assertEquals("file3", result.get(3));
            assertEquals("/destination/folder", result.get(4));
        }
    }
}
