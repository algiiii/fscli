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
@DisplayName("RmCommand Tests")
class RmCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private RmCommand rmCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("removes single file")
        void removesSingleFile() {
            try {
                CommandArguments args = new CommandArguments(List.of("file.txt"));

                String result = rmCommand.execute(args);

                assertEquals("", result);
                verify(fs).rm("file.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("removes multiple files")
        void removesMultipleFiles() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("file1.txt", "file2.txt", "file3.txt"));

                rmCommand.execute(args);

                verify(fs).rm("file1.txt");
                verify(fs).rm("file2.txt");
                verify(fs).rm("file3.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("removes file with path")
        void removesFileWithPath() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home/user/file.txt"));

                rmCommand.execute(args);

                verify(fs).rm("/home/user/file.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Validate Args Tests")
    class ValidateArgsTests {

        @Test
        @DisplayName("accepts single filename")
        void acceptsSingleFilename() {
            CommandArguments args = new CommandArguments(List.of("file.txt"));

            assertDoesNotThrow(() -> rmCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts multiple filenames")
        void acceptsMultipleFilenames() {
            CommandArguments args = new CommandArguments(Arrays.asList("file1.txt", "file2.txt"));

            assertDoesNotThrow(() -> rmCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> rmCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-r", "file.txt"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> rmCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = rmCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("rm") || help.contains("remove") || help.contains("file"));
        }
    }
}
