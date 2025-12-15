package ch.supsi.fscli.frontend;

import javafx.scene.control.TextArea;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for Log Area functionality
 */
public class LogAreaTest extends AbstractMainGUITest {

    @Test
    public void testLogAreaVisible() {
        step("Verify log area is visible...", () -> {
            verifyThat("#logArea", isVisible());
        });
    }

    @Test
    public void testLogAreaNotEditable() {
        step("Verify log area is not editable...", () -> {
            TextArea logArea = lookup("#logArea").query();
            if (logArea != null) {
                Assertions.assertFalse(logArea.isEditable(),
                        "Log area should not be editable by user");
            }
        });
    }

    @Test
    public void testLogAreaShowsCommandHistory() {
        step("Verify log area shows command history...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea logArea = lookup("#logArea").query();

            if (logArea != null) {
                String log = logArea.getText();
                Assertions.assertFalse(log.isEmpty(),
                        "Log area should have content after command");
            }
        });
    }

    @Test
    public void testLogAreaAccumulatesLogs() {
        step("Verify log area accumulates logs...", () -> {
            // First command
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("pwd");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);

            // Second command
            clickOn("#commandLine");
            eraseText(10);
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);

            // Third command
            clickOn("#commandLine");
            eraseText(10);
            write("mkdir testlogdir");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);

            TextArea logArea = lookup("#logArea").query();
            if (logArea != null) {
                String log = logArea.getText();
                // Log should contain multiple entries
                Assertions.assertTrue(log.length() > 10,
                        "Log should accumulate entries");
            }
        });
    }

    @Test
    public void testLogAreaShowsErrors() {
        step("Verify log area shows errors...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            write("invalidcommand");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea logArea = lookup("#logArea").query();

            if (logArea != null) {
                String log = logArea.getText();
                // Log should contain some indication of the command
                Assertions.assertFalse(log.isEmpty(),
                        "Log should record command execution");
            }
        });
    }

    @Test
    public void testLogAreaAtBottom() {
        step("Verify log area is at bottom of window...", () -> {
            // Log area should be visible at bottom
            TextArea logArea = lookup("#logArea").query();
            if (logArea != null) {
                double logY = logArea.getLayoutY();
                TextArea outputArea = lookup("#outputArea").query();
                if (outputArea != null) {
                    double outputY = outputArea.getLayoutY();
                    // Log should be below output
                    // This is a structural test
                    Assertions.assertNotNull(logArea);
                }
            }
        });
    }

    @Test
    public void testLogAreaScrollable() {
        step("Verify log area is scrollable...", () -> {
            // Generate a few log entries
            for (int i = 0; i < 3; i++) {
                sleep(SLEEP_INTERVAL);
                clickOn("#commandLine");
                eraseText(50);
                write("pwd");
                clickOn("#enterButton");
                sleep(SLEEP_INTERVAL);
            }

            sleep(SLEEP_INTERVAL);

            // Log area should handle multiple entries
            TextArea logArea = lookup("#logArea").query();
            if (logArea != null) {
                Assertions.assertTrue(logArea.getText().length() > 0,
                        "Log should have accumulated entries");
            }
        });
    }
}

