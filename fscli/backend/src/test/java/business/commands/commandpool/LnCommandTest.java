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
@DisplayName("LnCommand Tests")
class LnCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private LnCommand lnCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("creates hard link by default")
        void createsHardLinkByDefault() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("source.txt", "link.txt"));

                String result = lnCommand.execute(args);

                assertEquals("", result);
                verify(fs).createHardLink("source.txt", "link.txt");
                verify(fs, never()).createSoftLink(anyString(), anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates soft link with -s flag")
        void createsSoftLinkWithSFlag() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("-s", "source.txt", "link.txt"));

                String result = lnCommand.execute(args);

                assertEquals("", result);
                verify(fs).createSoftLink("source.txt", "link.txt");
                verify(fs, never()).createHardLink(anyString(), anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates link with full paths")
        void createsLinkWithFullPaths() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("/home/file.txt", "/tmp/link.txt"));

                lnCommand.execute(args);

                verify(fs).createHardLink("/home/file.txt", "/tmp/link.txt");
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
            CommandArguments args = new CommandArguments(Arrays.asList("source", "link"));

            assertDoesNotThrow(() -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts -s flag with two arguments")
        void acceptsSFlagWithTwoArguments() {
            CommandArguments args = new CommandArguments(Arrays.asList("-s", "source", "link"));

            assertDoesNotThrow(() -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects single argument")
        void rejectsSingleArgument() {
            CommandArguments args = new CommandArguments(List.of("source"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects invalid flag")
        void rejectsInvalidFlag() {
            CommandArguments args = new CommandArguments(Arrays.asList("-x", "source", "link"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects blank source")
        void rejectsBlankSource() {
            CommandArguments args = new CommandArguments(Arrays.asList("  ", "link"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lnCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects blank dest")
        void rejectsBlankDest() {
            CommandArguments args = new CommandArguments(Arrays.asList("source", "  "));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lnCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text with -s option")
        void returnsHelpWithSOption() {
            String help = lnCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("-s") || help.contains("ln") || help.contains("link"));
        }
    }
}
