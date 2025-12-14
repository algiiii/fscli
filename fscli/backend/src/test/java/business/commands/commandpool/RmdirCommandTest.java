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
@DisplayName("RmdirCommand Tests")
class RmdirCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private RmdirCommand rmdirCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("removes single directory")
        void removesSingleDirectory() {
            try {
                CommandArguments args = new CommandArguments(List.of("mydir"));

                String result = rmdirCommand.execute(args);

                assertEquals("", result);
                verify(fs).rmdir("mydir");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("removes multiple directories")
        void removesMultipleDirectories() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("dir1", "dir2", "dir3"));

                rmdirCommand.execute(args);

                verify(fs).rmdir("dir1");
                verify(fs).rmdir("dir2");
                verify(fs).rmdir("dir3");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("removes directory with path")
        void removesDirectoryWithPath() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home/user/mydir"));

                rmdirCommand.execute(args);

                verify(fs).rmdir("/home/user/mydir");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts single directory name")
        void acceptsSingleDirectoryName() {
            CommandArguments args = new CommandArguments(List.of("mydir"));

            assertDoesNotThrow(() -> rmdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts multiple directory names")
        void acceptsMultipleDirectoryNames() {
            CommandArguments args = new CommandArguments(Arrays.asList("dir1", "dir2"));

            assertDoesNotThrow(() -> rmdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> rmdirCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-p", "mydir"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> rmdirCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = rmdirCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("rmdir") || help.contains("directory"));
        }
    }
}
