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
@DisplayName("TouchCommand Tests")
class TouchCommandTest {

    @Mock
    private FileSystemService fs;

    @InjectMocks
    private TouchCommand touchCommand;

    @Nested
    @DisplayName("Execute Tests")
    class ExecuteTests {

        @Test
        @DisplayName("creates single file")
        void createsSingleFile() {
            try {
                CommandArguments args = new CommandArguments(List.of("file.txt"));

                String result = touchCommand.execute(args);

                assertEquals("", result);
                verify(fs).touch("file.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates multiple files")
        void createsMultipleFiles() {
            try {
                CommandArguments args = new CommandArguments(Arrays.asList("file1.txt", "file2.txt", "file3.txt"));

                touchCommand.execute(args);

                verify(fs).touch("file1.txt");
                verify(fs).touch("file2.txt");
                verify(fs).touch("file3.txt");
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("creates file with path")
        void createsFileWithPath() {
            try {
                CommandArguments args = new CommandArguments(List.of("/home/user/newfile.txt"));

                touchCommand.execute(args);

                verify(fs).touch("/home/user/newfile.txt");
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

            assertDoesNotThrow(() -> touchCommand.validateArgs(args));
        }

        @Test
        @DisplayName("accepts multiple filenames")
        void acceptsMultipleFilenames() {
            CommandArguments args = new CommandArguments(Arrays.asList("file1.txt", "file2.txt"));

            assertDoesNotThrow(() -> touchCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects no arguments")
        void rejectsNoArguments() {
            CommandArguments args = new CommandArguments(Collections.emptyList());

            assertThrows(InvalidCommandArgumentException.class,
                    () -> touchCommand.validateArgs(args));
        }

        @Test
        @DisplayName("rejects flags")
        void rejectsFlags() {
            CommandArguments args = new CommandArguments(Arrays.asList("-c", "file.txt"));

            assertThrows(InvalidCommandArgumentException.class,
                    () -> touchCommand.validateArgs(args));
        }
    }

    @Nested
    @DisplayName("GetHelp Tests")
    class GetHelpTests {

        @Test
        @DisplayName("returns help text")
        void returnsHelpText() {
            String help = touchCommand.getHelp();

            assertNotNull(help);
            assertTrue(help.contains("touch") || help.contains("file"));
        }
    }
}
