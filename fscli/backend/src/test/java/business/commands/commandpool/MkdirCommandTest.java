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
@DisplayName("MkdirCommand Tests")
class MkdirCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private MkdirCommand mkdirCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("creates single directory")
        void createsSingleDirectory() {
            try {
                CommandArguments args = new CommandArguments(List.of("newdir"));

                String result = mkdirCommand.execute(args);

                assertEquals("", result);
                verify(fs).mkdir("newdir");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates multiple directories")
        void createsMultipleDirectories() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("dir1", "dir2", "dir3"));

                mkdirCommand.execute(args);

                verify(fs).mkdir("dir1");
                verify(fs).mkdir("dir2");
                verify(fs).mkdir("dir3");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates directory with path")
        void createsDirectoryWithPath() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home/user/newdir"));

                mkdirCommand.execute(args);

                verify(fs).mkdir("/home/user/newdir");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("throws when no operands")
        void throwsWhenNoOperands() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mkdirCommand.execute(args));
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts single directory name")
        void acceptsSingleDirectoryName() {
            CommandArguments args = new CommandArguments(List.of("newdir"));

            assertDoesNotThrow(() -> mkdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts multiple directory names")
        void acceptsMultipleDirectoryNames() {
            CommandArguments args = new CommandArguments(Arrays.asList("dir1", "dir2"));

            assertDoesNotThrow(() -> mkdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mkdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-p", "newdir"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> mkdirCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = mkdirCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("mkdir") || help.contains("directory"));
        }
    }
}
