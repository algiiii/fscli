package business.commands.commandpool;

import business.FileSystem.FileSystemService;
import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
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
@DisplayName("MvCommand Tests")
class MvCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private MvCommand mvCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("moves file to new location")
        void movesFileToNewLocation() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("file.txt", "newdir/file.txt"));

                String result = mvCommand.execute(args);

                assertEquals("", result);
                verify(fs).mv("file.txt", "newdir/file.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("renames file")
        void renamesFile() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("oldname.txt", "newname.txt"));

                mvCommand.execute(args);

                verify(fs).mv("oldname.txt", "newname.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("moves with full paths")
        void movesWithFullPaths() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("/home/file.txt", "/tmp/file.txt"));

                mvCommand.execute(args);

                verify(fs).mv("/home/file.txt", "/tmp/file.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty when source is blank")
        void returnsEmptyWhenSourceBlank() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("  ", "dest"));

                String result = mvCommand.execute(args);

                assertEquals("", result);
                verify(fs, never()).mv(anyString(), anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty when dest is blank")
        void returnsEmptyWhenDestBlank() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("source", "  "));

                String result = mvCommand.execute(args);

                assertEquals("", result);
                verify(fs, never()).mv(anyString(), anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts two arguments")
        void acceptsTwoArguments() {
            CommandArguments args = new CommandArguments(Arrays.asList("source", "dest"));

            assertDoesNotThrow(() -> mvCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mvCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects single argument")
        void rejectsSingleArgument() {
            CommandArguments args = new CommandArguments(List.of("source"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mvCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects three arguments")
        void rejectsThreeArguments() {
            CommandArguments args = new CommandArguments(Arrays.asList("a", "b", "c"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mvCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-f", "source", "dest"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mvCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = mvCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("mv") || help.contains("move"));
        }
    }
}
