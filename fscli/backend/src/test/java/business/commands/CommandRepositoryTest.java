package business.commands;

import business.commands.commandpool.*;
import exceptions.CommandNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CommandRepository Tests")
class CommandRepositoryTest {

    @Mock private CdCommand cdCommand;
    @Mock private ClearCommand clearCommand;
    @Mock private HelpCommand helpCommand;
    @Mock private LnCommand lnCommand;
    @Mock private LsCommand lsCommand;
    @Mock private MvCommand mvCommand;
    @Mock private PwdCommand pwdCommand;
    @Mock private RmCommand rmCommand;
    @Mock private RmdirCommand rmdirCommand;
    @Mock private TouchCommand touchCommand;
    @Mock private MkdirCommand mkdirCommand;
    @Mock private ICommand customCommand;

    private CommandRepository repository;

    @BeforeEach
    void setUp() {
        repository = new CommandRepository(
                cdCommand, clearCommand, helpCommand, lnCommand,
                lsCommand, mvCommand, pwdCommand, rmCommand,
                rmdirCommand, touchCommand, mkdirCommand
        );
    }

    @Nested
    @DisplayName("Built-in Commands Tests")
    class BuiltInCommandsTests {

        @Test
        @DisplayName("has all built-in commands")
        void hasAllBuiltInCommands() {
            assertTrue(repository.hasCommand("cd"));
            assertTrue(repository.hasCommand("clear"));
            assertTrue(repository.hasCommand("help"));
            assertTrue(repository.hasCommand("ln"));
            assertTrue(repository.hasCommand("ls"));
            assertTrue(repository.hasCommand("mv"));
            assertTrue(repository.hasCommand("pwd"));
            assertTrue(repository.hasCommand("rm"));
            assertTrue(repository.hasCommand("rmdir"));
            assertTrue(repository.hasCommand("touch"));
            assertTrue(repository.hasCommand("mkdir"));
        }

        @Test
        @DisplayName("getCommand returns correct command instance")
        void getCommandReturnsCorrectInstance() {
            try {
                assertSame(cdCommand, repository.getCommand("cd"));
                assertSame(lsCommand, repository.getCommand("ls"));
                assertSame(pwdCommand, repository.getCommand("pwd"));
            } catch (CommandNotFoundException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("hasCommand returns false for unknown command")
        void hasCommandReturnsFalseForUnknown() {
            assertFalse(repository.hasCommand("unknowncmd"));
            assertFalse(repository.hasCommand("cat"));
            assertFalse(repository.hasCommand("grep"));
        }
    }

    @Nested
    @DisplayName("Dynamic Command Management Tests")
    class DynamicCommandManagementTests {

        @Test
        @DisplayName("addCommand adds new command successfully")
        void addCommandSuccessfully() {
            boolean result = repository.addCommand("custom", customCommand);

            assertTrue(result);
            assertTrue(repository.hasCommand("custom"));
        }

        @Test
        @DisplayName("addCommand returns false for existing command")
        void addCommandReturnsFalseForExisting() {
            boolean result = repository.addCommand("ls", customCommand);

            assertFalse(result);
        }

        @Test
        @DisplayName("removeCommand removes existing command")
        void removeCommandRemovesExisting() {
            repository.addCommand("custom", customCommand);
            assertTrue(repository.hasCommand("custom"));

            boolean result = repository.removeCommand("custom");

            assertTrue(result);
            assertFalse(repository.hasCommand("custom"));
        }

        @Test
        @DisplayName("removeCommand returns false for nonexistent command")
        void removeCommandReturnsFalseForNonexistent() {
            boolean result = repository.removeCommand("nonexistent");

            assertFalse(result);
        }

        @Test
        @DisplayName("can remove and re-add built-in command")
        void canRemoveAndReAddBuiltIn() {
            assertTrue(repository.removeCommand("pwd"));
            assertFalse(repository.hasCommand("pwd"));

            assertTrue(repository.addCommand("pwd", pwdCommand));
            assertTrue(repository.hasCommand("pwd"));
        }
    }

    @Nested
    @DisplayName("GetCommand Exception Tests")
    class GetCommandExceptionTests {

        @Test
        @DisplayName("getCommand throws exception for unknown command")
        void getCommandThrowsForUnknown() {
            assertThrows(CommandNotFoundException.class,
                    () -> repository.getCommand("unknown"));
        }

        @Test
        @DisplayName("getCommand throws exception for removed command")
        void getCommandThrowsForRemoved() {
            repository.removeCommand("cd");

            assertThrows(CommandNotFoundException.class,
                    () -> repository.getCommand("cd"));
        }

        @Test
        @DisplayName("getCommand throws exception for null key")
        void getCommandThrowsForNull() {
            assertThrows(CommandNotFoundException.class,
                    () -> repository.getCommand(null));
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("hasCommand returns false for null")
        void hasCommandReturnsFalseForNull() {
            assertFalse(repository.hasCommand(null));
        }

        @Test
        @DisplayName("hasCommand returns false for empty string")
        void hasCommandReturnsFalseForEmpty() {
            assertFalse(repository.hasCommand(""));
        }

        @Test
        @DisplayName("command names are case sensitive")
        void commandNamesAreCaseSensitive() {
            assertTrue(repository.hasCommand("ls"));
            assertFalse(repository.hasCommand("LS"));
            assertFalse(repository.hasCommand("Ls"));
        }
    }
}
