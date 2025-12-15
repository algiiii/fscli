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

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("ClearCommand Tests")
class ClearCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private ClearCommand clearCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("returns clear signal")
        void returnsClearSignal() {
            try {
                CommandArguments args = new CommandArguments(Collections.emptyList());

                String result = clearCommand.execute(args);

                assertEquals("__CLEAR__", result);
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

            assertDoesNotThrow(() -> clearCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects operands")
        void rejectsOperands() {
            CommandArguments args = new CommandArguments(List.of("something"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> clearCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(List.of("-x"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> clearCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text (can be empty)")
        void returnsHelpText() {
            String help = clearCommand.getHelp();

            assertNotNull(help);
        }
    }
}
