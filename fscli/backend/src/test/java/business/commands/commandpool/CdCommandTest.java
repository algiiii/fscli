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
@DisplayName("CdCommand Tests")
class CdCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private CdCommand cdCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("changes to specified directory")
        void changesToSpecifiedDirectory() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home/user"));

                String result = cdCommand.execute(args);

                assertEquals("", result);
                verify(fs).cd("/home/user");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("changes to parent directory")
        void changesToParentDirectory() {
            try {
                CommandArguments args = new CommandArguments(List.of(".."));

                cdCommand.execute(args);

                verify(fs).cd("..");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty when path is blank")
        void returnsEmptyWhenPathBlank() {
            try {
                CommandArguments args = new CommandArguments(List.of("  "));

                String result = cdCommand.execute(args);

                assertEquals("", result);
                verify(fs, never()).cd(anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts single path argument")
        void acceptsSinglePathArgument() {
            CommandArguments args = new CommandArguments(List.of("/home"));

            assertDoesNotThrow(() -> cdCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> cdCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects multiple arguments")
        void rejectsMultipleArguments() {
            CommandArguments args = new CommandArguments(Arrays.asList("/home", "/etc"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> cdCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-l", "/home"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> cdCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = cdCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("cd") || help.contains("directory"));
        }
    }
}
