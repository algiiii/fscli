package ch.supsi.fscli.frontend;

import javafx.scene.control.TextArea;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for Output Area functionality
 */
public class OutputAreaTest extends AbstractMainGUITest {

    @Test
    public void testOutputAreaVisible() {
        step("Verify output area is visible...", () -> {
            verifyThat("#outputArea", isVisible());
        });
    }

    @Test
    public void testOutputAreaNotEditable() {
        step("Verify output area is not editable...", () -> {
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertNotNull(outputArea);
            Assertions.assertFalse(outputArea.isEditable(),
                    "Output area should not be editable by user");
        });
    }

    @Test
    public void testOutputAreaShowsCommandOutput() {
        step("Verify output area shows command output...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();

            Assertions.assertFalse(output.isEmpty(),
                    "Output area should have content after command");
            Assertions.assertTrue(output.contains("/"),
                    "pwd output should contain /");
        });
    }

    @Test
    public void testOutputAreaAccumulatesOutput() {
        step("Verify output area accumulates output...", () -> {
            // First command
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            int firstLength = outputArea.getText().length();

            // Second command
            clickOn("#commandLine");
            eraseText(10);
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            int secondLength = outputArea.getText().length();

            Assertions.assertTrue(secondLength >= firstLength,
                    "Output should accumulate with each command");
        });
    }

    @Test
    public void testClearClearsOutputArea() {
        step("Verify clear command clears output area...", () -> {
            // First generate some output
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(10);
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);

            // Now clear
            clickOn("#commandLine");
            eraseText(10);
            write("clear");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();

            Assertions.assertTrue(output.isEmpty() || output.isBlank(),
                    "Output area should be empty after clear");
        });
    }

    @Test
    public void testOutputAreaShowsErrors() {
        step("Verify output area shows error messages...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("nonexistentcommand");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();

            Assertions.assertTrue(
                    output.contains("not found") || output.contains("error") ||
                            output.contains("command"),
                    "Output should show error for invalid command");
        });
    }

    @Test
    public void testOutputAreaScrollable() {
        step("Verify output area is scrollable...", () -> {
            // Generate lots of output
            for (int i = 0; i < 5; i++) {
                sleep(SLEEP_INTERVAL);
                clickOn("#commandLine");
                eraseText(20);
                write("ls");
                clickOn("#enterButton");
            }

            sleep(SLEEP_INTERVAL);

            // Output area should be in a scrollpane
            verifyThat("#scrollPaneForOutput", isVisible());
        });
    }

    @Test
    public void testOutputAreaShowsLsOutput() {
        step("Verify ls command output in output area...", () -> {
            // Create something first
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("mkdir testdir");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);
            write("touch testfile.txt");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(20);
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();

            Assertions.assertTrue(
                    output.contains("testdir") || output.contains("testfile"),
                    "ls should list created items");
        });
    }
}

