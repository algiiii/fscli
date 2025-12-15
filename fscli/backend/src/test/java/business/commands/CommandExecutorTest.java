package business.commands;

import business.commands.commandpool.ICommand;
import exceptions.CommandNotFoundException;
import exceptions.FSException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CommandExecutor Tests")
class CommandExecutorTest {

    @Mock
    private ICommandRepository repository;

    @Mock
    private ICommand mockCommand;

    @InjectMocks
    private CommandExecutor executor;

    @Nested
    @DisplayName("Command Execution Tests")
    class CommandExecutionTests {

        @Test
        @DisplayName("executes command successfully")
        void executesCommandSuccessfully() {
            try {
                List<String> args = Arrays.asList("ls", "directory");
                when(repository.hasCommand("ls")).thenReturn(true);
                when(repository.getCommand("ls")).thenReturn(mockCommand);
                when(mockCommand.execute(any(CommandArguments.class))).thenReturn("file1.txt file2.txt");

                String result = executor.execute(args);

                assertEquals("file1.txt file2.txt", result);
                verify(mockCommand).validateArgs(any(CommandArguments.class));
                verify(mockCommand).execute(any(CommandArguments.class));
            } catch (FSException | CommandNotFoundException e) {
                fail("Should not throw exception: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("executes command with no arguments")
        void executesCommandWithNoArgs() {
            try {
                List<String> args = List.of("pwd");
                when(repository.hasCommand("pwd")).thenReturn(true);
                when(repository.getCommand("pwd")).thenReturn(mockCommand);
                when(mockCommand.execute(any(CommandArguments.class))).thenReturn("/home/user");

                String result = executor.execute(args);

                assertEquals("/home/user", result);
            } catch (FSException | CommandNotFoundException e) {
                fail("Should not throw exception: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns help when --help flag is present")
        void returnsHelpWhenHelpFlagPresent() {
            try {
                List<String> args = Arrays.asList("mkdir", "--help");
                when(repository.hasCommand("mkdir")).thenReturn(true);
                when(repository.getCommand("mkdir")).thenReturn(mockCommand);
                when(mockCommand.getHelp()).thenReturn("mkdir: create directories");

                String result = executor.execute(args);

                assertEquals("mkdir: create directories", result);
                verify(mockCommand).getHelp();
                verify(mockCommand, never()).execute(any());
            } catch (FSException | CommandNotFoundException e) {
                fail("Should not throw exception: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Error Handling Tests")
    class ErrorHandlingTests {

        @Test
        @DisplayName("throws CommandNotFoundException for unknown command")
        void throwsExceptionForUnknownCommand() {
            List<String> args = List.of("unknowncmd");
            when(repository.hasCommand("unknowncmd")).thenReturn(false);

            assertThrows(CommandNotFoundException.class, () -> executor.execute(args));
        }

        @Test
        @DisplayName("propagates FSException from command execution")
        void propagatesFSExceptionFromCommand() {
            try {
                List<String> args = Arrays.asList("cd", "nonexistent");
                when(repository.hasCommand("cd")).thenReturn(true);
                when(repository.getCommand("cd")).thenReturn(mockCommand);
                doThrow(new exceptions.PathNotFoundException("Directory not found")).when(mockCommand).execute(any(CommandArguments.class));

                assertThrows(FSException.class, () -> executor.execute(args));
            } catch (CommandNotFoundException | FSException e) {
                fail("Should not throw exception in setup: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("propagates FSException from validation")
        void propagatesFSExceptionFromValidation() {
            try {
                List<String> args = Arrays.asList("rm", "-r");
                when(repository.hasCommand("rm")).thenReturn(true);
                when(repository.getCommand("rm")).thenReturn(mockCommand);
                doThrow(new exceptions.InvalidCommandArgumentException("Missing argument")).when(mockCommand).validateArgs(any(CommandArguments.class));

                assertThrows(FSException.class, () -> executor.execute(args));
                verify(mockCommand, never()).execute(any());
            } catch (CommandNotFoundException | FSException e) {
                fail("Should not throw exception in setup: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Argument Passing Tests")
    class ArgumentPassingTests {

        @Test
        @DisplayName("passes correct arguments to command")
        void passesCorrectArgsToCommand() {
            try {
                List<String> args = Arrays.asList("touch", "-f", "file.txt");
                when(repository.hasCommand("touch")).thenReturn(true);
                when(repository.getCommand("touch")).thenReturn(mockCommand);
                when(mockCommand.execute(any(CommandArguments.class))).thenReturn("");

                executor.execute(args);

                verify(mockCommand).validateArgs(argThat(cmdArgs ->
                        cmdArgs.hasFlag('f') && cmdArgs.getOperand(0).equals("file.txt")
                ));
            } catch (FSException | CommandNotFoundException e) {
                fail("Should not throw exception: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("strips command name from arguments")
        void stripsCommandNameFromArgs() {
            try {
                List<String> args = Arrays.asList("mkdir", "folder1", "folder2");
                when(repository.hasCommand("mkdir")).thenReturn(true);
                when(repository.getCommand("mkdir")).thenReturn(mockCommand);
                when(mockCommand.execute(any(CommandArguments.class))).thenReturn("");

                executor.execute(args);

                verify(mockCommand).validateArgs(argThat(cmdArgs ->
                        cmdArgs.operandSize() == 2 &&
                                cmdArgs.getOperand(0).equals("folder1") &&
                                cmdArgs.getOperand(1).equals("folder2")
                ));
            } catch (FSException | CommandNotFoundException e) {
                fail("Should not throw exception: " + e.getMessage());
            }
        }
    }
}
