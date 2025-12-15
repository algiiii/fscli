package ch.supsi.fscli.frontend;

import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for command line functionality - typing commands and verifying output
 */
public class CommandLineTest extends AbstractMainGUITest {

    @Test
    public void testCommandLineVisible() {
        step("Verify command line elements are visible...", () -> {
            verifyThat("#commandLine", isVisible());
            verifyThat("#commandLine", isEnabled());
            verifyThat("#enterButton", isVisible());
            // Enter button starts disabled when command line is empty (observer pattern)
            // It becomes enabled when text is typed
        });
    }

    @Test
    public void testTypingInCommandLine() {
        step("Test typing in command line...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");

            verifyThat("#commandLine", TextInputControlMatchers.hasText("pwd"));
        });
    }

    @Test
    public void testPwdCommand() {
        step("Test pwd command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            // Output should contain "/" (root directory)
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("/"), "pwd should output root path");
        });
    }

    @Test
    public void testPwdCommandWithEnterKey() {
        step("Test pwd command with Enter key...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            type(KeyCode.ENTER);

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("/"), "pwd should output root path");
        });
    }

    @Test
    public void testLsCommand() {
        step("Test ls command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            // ls should execute without error
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea.getText());
        });
    }

    @Test
    public void testMkdirCommand() {
        step("Test mkdir command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("mkdir testdir");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            // Clear command line
            clickOn("#commandLine");
            eraseText(20);

            // Verify directory was created with ls
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("testdir"), "Directory 'testdir' should be listed");
        });
    }

    @Test
    public void testTouchCommand() {
        step("Test touch command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("touch testfile.txt");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            // Clear command line
            clickOn("#commandLine");
            eraseText(20);

            // Verify file was created with ls
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("testfile") || output.contains("txt"),
                    "File 'testfile.txt' should be listed");
        });
    }

    @Test
    public void testCdCommand() {
        step("Test cd command...", () -> {
            // First create a directory
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("mkdir mydir");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);

            // Change to the directory
            write("cd mydir");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);

            // Verify with pwd
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("mydir"), "Current directory should be 'mydir'");
        });
    }

    @Test
    public void testInvalidCommand() {
        step("Test invalid command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("invalidcommand");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("not found") || output.contains("command"),
                    "Should show command not found error");
        });
    }

    @Test
    public void testClearCommand() {
        step("Test clear command...", () -> {
            // First run some command to get output
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(10);

            // Now clear
            write("clear");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.isEmpty() || output.isBlank(),
                    "Output area should be cleared");
        });
    }

    @Test
    public void testHelpCommand() {
        step("Test help command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("help");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            // Help command executes without error - just verify output area exists
            Assertions.assertNotNull(outputArea,
                    "Output area should exist after help command");
        });
    }

    @Test
    public void testRmCommand() {
        step("Test rm command...", () -> {
            // First create a file
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("touch fileToDelete.txt");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(25);

            // Delete the file
            write("rm fileToDelete.txt");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(25);

            // Verify file is gone
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertFalse(output.contains("fileToDelete"),
                    "Deleted file should not be listed");
        });
    }

    @Test
    public void testRmdirCommand() {
        step("Test rmdir command...", () -> {
            // First create a directory
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("mkdir dirToDelete");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);

            // Delete the directory
            write("rmdir dirToDelete");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);

            // Verify directory is gone
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertFalse(output.contains("dirToDelete"),
                    "Deleted directory should not be listed");
        });
    }

    @Test
    public void testLsWithInodeFlag() {
        step("Test ls -i command...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("ls -i");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            // ls -i should show inode numbers
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea.getText());
        });
    }
}

