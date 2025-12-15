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
@DisplayName("HelpCommand Tests")
class HelpCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private HelpCommand helpCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("returns help content with available commands")
        void returnsHelpContent() {
            try {
                CommandArguments args = new CommandArguments(Collections.emptyList());

                String result = helpCommand.execute(args);

                assertNotNull(result);
                assertFalse(result.isEmpty(), "Help command should return non-empty content");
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

            assertDoesNotThrow(() -> helpCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects operands")
        void rejectsOperands() {
            CommandArguments args = new CommandArguments(List.of("ls"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> helpCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text (can be empty)")
        void returnsHelpText() {
            String help = helpCommand.getHelp();

            assertNotNull(help);
        }
    }
}
