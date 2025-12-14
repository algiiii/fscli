package business.commands.commandpool;

import business.FileSystem.FileSystemService;
import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PwdCommand Tests")
class PwdCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private PwdCommand pwdCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("returns current working directory")
        void returnsCurrentWorkingDirectory() {
            try {
                CommandArguments args = new CommandArguments(Collections.emptyList());
                when(fs.pwd()).thenReturn("/home/user");

                String result = pwdCommand.execute(args);

                assertEquals("/home/user", result);
                verify(fs).pwd();
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns root directory")
        void returnsRootDirectory() {
            try {
                CommandArguments args = new CommandArguments(Collections.emptyList());
                when(fs.pwd()).thenReturn("/");

                String result = pwdCommand.execute(args);

                assertEquals("/", result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts no arguments")
        void acceptsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertDoesNotThrow(() -> pwdCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects operands")
        void rejectsOperands() {
            CommandArguments args = new CommandArguments(List.of("some-path"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> pwdCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(List.of("-l"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> pwdCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = pwdCommand.getHelp();

            assertNotNull(help);
            assertFalse(help.isEmpty());
            assertTrue(help.toLowerCase().contains("pwd") || help.contains("directory"));
        }
    }
}
