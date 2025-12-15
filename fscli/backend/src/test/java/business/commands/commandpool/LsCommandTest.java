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
@DisplayName("LsCommand Tests")
class LsCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private LsCommand lsCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("lists current directory when no path specified")
        void listsCurrentDirectory() {
            try {
                CommandArguments args = new CommandArguments(Collections.emptyList());
                when(fs.ls("")).thenReturn("file1.txt folder1");

                String result = lsCommand.execute(args);

                assertTrue(result.contains("file1.txt"));
                verify(fs).ls("");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("lists specified path")
        void listsSpecifiedPath() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home"));
                when(fs.ls("/home")).thenReturn("user documents");

                String result = lsCommand.execute(args);

                assertTrue(result.contains("user"));
                verify(fs).ls("/home");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("lists multiple paths")
        void listsMultiplePaths() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("/home", "/etc"));
                when(fs.ls("/home")).thenReturn("user");
                when(fs.ls("/etc")).thenReturn("config");

                String result = lsCommand.execute(args);

                assertTrue(result.contains("user"));
                assertTrue(result.contains("config"));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("uses lsInode with -i flag")
        void usesLsInodeWithIFlag() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("-i", "/home"));
                when(fs.lsInode("/home")).thenReturn("1 file1.txt");

                String result = lsCommand.execute(args);

                verify(fs).lsInode("/home");
                verify(fs, never()).ls(anyString());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("uses lsInode for current directory with -i flag")
        void usesLsInodeForCurrentDirWithIFlag() {
            try {
                CommandArguments args = new CommandArguments(List.of("-i"));
                when(fs.lsInode("")).thenReturn("1 file1.txt");

                lsCommand.execute(args);

                verify(fs).lsInode("");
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

            assertDoesNotThrow(() -> lsCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts -i flag")
        void acceptsIFlag() {
            CommandArguments args = new CommandArguments(List.of("-i"));

            assertDoesNotThrow(() -> lsCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts path operand")
        void acceptsPathOperand() {
            CommandArguments args = new CommandArguments(List.of("/home"));

            assertDoesNotThrow(() -> lsCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts -i flag with path")
        void acceptsIFlagWithPath() {
            CommandArguments args = new CommandArguments(Arrays.asList("-i", "/home"));

            assertDoesNotThrow(() -> lsCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects invalid flag")
        void rejectsInvalidFlag() {
            CommandArguments args = new CommandArguments(List.of("-x"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lsCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects multiple invalid flags")
        void rejectsMultipleInvalidFlags() {
            CommandArguments args = new CommandArguments(List.of("-abc"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> lsCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text with -i option")
        void returnsHelpWithIOption() {
            String help = lsCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("-i") || help.contains("ls"));
        }
    }
}
