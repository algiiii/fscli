package ch.supsi.fscli.frontend;

import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for Help and About dialogs
 */
public class HelpAboutTest extends AbstractMainGUITest {

    @Test
    public void testOpenHelpDialog() {
        step("Open Help dialog...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify help window opened - should have a close button
            Button closeButton = lookup("#closeButton").query();
            Assertions.assertNotNull(closeButton, "Help dialog should have a close button");
        });
    }

    @Test
    public void testHelpDialogContent() {
        step("Verify Help dialog content...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Help dialog should be scrollable
            ScrollPane scrollPane = lookup(".scroll-pane").query();
            Assertions.assertNotNull(scrollPane, "Help dialog should have scrollable content");
        });
    }

    @Test
    public void testCloseHelpDialog() {
        step("Close Help dialog...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Click close button
            clickOn("#closeButton");

            sleep(SLEEP_INTERVAL);
            // Help dialog should be closed - main window should be visible again
            verifyThat("#commandLine", isVisible());
        });
    }

    @Test
    public void testOpenAboutDialog() {
        step("Open About dialog...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#aboutMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // About dialog should show application information
            // Usually contains version, developer info, etc.
        });
    }

    @Test
    public void testHelpContainsCommands() {
        step("Verify Help contains command documentation...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // The help dialog should contain command information
            // We can't easily verify text content, but we verify structure exists
            ScrollPane scrollPane = lookup(".scroll-pane").query();
            Assertions.assertNotNull(scrollPane);
            Assertions.assertTrue(scrollPane.getContent() != null,
                    "Help content should not be empty");
        });
    }

    @Test
    public void testHelpScrolling() {
        step("Test Help dialog scrolling...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify scrolling works
            ScrollPane scrollPane = lookup(".scroll-pane").query();
            Assertions.assertNotNull(scrollPane);

            double initialVvalue = scrollPane.getVvalue();
            scrollPane.setVvalue(0.5); // Scroll to middle
            Assertions.assertNotEquals(initialVvalue, scrollPane.getVvalue(),
                    "Scrolling should change scroll position");
        });
    }

    @Test
    public void testHelpDialogCloseButtonText() {
        step("Verify Help dialog close button text...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            Button closeButton = lookup("#closeButton").query();
            Assertions.assertNotNull(closeButton);
            Assertions.assertTrue(
                    closeButton.getText().toLowerCase().contains("close") ||
                            closeButton.getText().toLowerCase().contains("chiudi"),
                    "Close button should have appropriate text");
        });
    }
}

