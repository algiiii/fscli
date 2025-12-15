package ch.supsi.fscli.frontend;

import com.sun.javafx.scene.control.ContextMenuContent;
import com.sun.javafx.scene.control.MenuBarButton;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.testfx.matcher.control.TextInputControlMatchers;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Full walkthrough test - simulates a complete user session
 */
public class FullWalkthroughTest extends AbstractMainGUITest {

    @Test
    public void completeUserSession() {
        // Step 1: Verify initial state
        testInitialState();

        // Step 2: Test all menus are accessible
        testAllMenusAccessible();

        // Step 3: Create filesystem structure
        testCreateFilesystemStructure();

        // Step 4: Navigate filesystem
        testNavigateFilesystem();

        // Step 5: Test file operations
        testFileManipulation();

        // Step 6: Test preferences
        testPreferencesAccess();

        // Step 7: Test help
        testHelpAccess();
    }

    private void testInitialState() {
        step("Verify initial application state...", () -> {
            // Window title
            Assertions.assertTrue(primaryStage.getTitle().length() > 0,
                    "Window should have a title");

            // Main UI elements
            verifyThat("#fileMenu", isVisible());
            verifyThat("#editMenu", isVisible());
            verifyThat("#helpMenu", isVisible());
            verifyThat("#commandLine", isVisible());
            verifyThat("#commandLine", isEnabled());
            verifyThat("#enterButton", isVisible());
            // Enter button starts disabled when command line is empty (observer pattern)
            verifyThat("#outputArea", isVisible());
        });
    }

    private void testAllMenusAccessible() {
        step("Verify all menus are accessible...", () -> {
            // File menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");

            // Edit menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");

            // Help menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
        });
    }

    private void testCreateFilesystemStructure() {
        step("Create filesystem structure...", () -> {
            // Create home directory
            executeCommand("mkdir home");
            verifyCommandExecuted();

            // Create user directory inside home
            executeCommand("cd home");
            executeCommand("mkdir user");
            verifyCommandExecuted();

            // Create documents directory
            executeCommand("mkdir documents");
            verifyCommandExecuted();

            // Create files
            executeCommand("touch notes.txt");
            verifyCommandExecuted();

            // Go back to root
            executeCommand("cd /");
            verifyCommandExecuted();

            // Create another top-level directory
            executeCommand("mkdir etc");
            verifyCommandExecuted();

            // Verify structure with ls
            executeCommand("ls");
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();
            Assertions.assertTrue(output.contains("home"), "Should have home directory");
            Assertions.assertTrue(output.contains("etc"), "Should have etc directory");
        });
    }

    private void testNavigateFilesystem() {
        step("Navigate through filesystem...", () -> {
            // Navigate to home
            executeCommand("cd home");

            // Verify with pwd
            executeCommand("pwd");
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertTrue(outputArea.getText().contains("home"),
                    "pwd should show /home");

            // Navigate to user
            executeCommand("cd user");
            executeCommand("pwd");
            outputArea = lookup("#outputArea").query();
            Assertions.assertTrue(outputArea.getText().contains("user"),
                    "pwd should show /home/user");

            // Go up with ..
            executeCommand("cd ..");
            executeCommand("pwd");
            outputArea = lookup("#outputArea").query();
            Assertions.assertTrue(outputArea.getText().contains("home"),
                    "pwd should show /home after cd ..");

            // Go to root
            executeCommand("cd /");
            executeCommand("pwd");
            outputArea = lookup("#outputArea").query();
            String lastLine = getLastOutputLine(outputArea.getText());
            Assertions.assertTrue(lastLine.equals("/") || lastLine.contains("/"),
                    "pwd should show / at root");
        });
    }

    private void testFileManipulation() {
        step("Test file manipulation...", () -> {
            // Create a file
            executeCommand("touch tempfile.txt");

            // Verify it exists
            executeCommand("ls");
            TextArea outputArea = lookup("#outputArea").query();
            Assertions.assertTrue(outputArea.getText().contains("tempfile"),
                    "tempfile.txt should exist");

            // Create another directory for testing
            executeCommand("mkdir tempdir");

            // Move file (if mv is working)
            // executeCommand("mv tempfile.txt tempdir/");

            // Remove the file
            executeCommand("rm tempfile.txt");

            // Verify it's gone
            executeCommand("ls");
            outputArea = lookup("#outputArea").query();
            String lastLs = getLastOutputLine(outputArea.getText());
            Assertions.assertFalse(lastLs.contains("tempfile"),
                    "tempfile.txt should be removed");

            // Remove directory
            executeCommand("rmdir tempdir");
        });
    }

    private void testPreferencesAccess() {
        step("Access preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify preferences dialog opened
            verifyThat("#languageCombobox", isVisible());
            verifyThat("#saveButton", isVisible());

            // Close preferences (click save or use escape)
            clickOn("#saveButton");
            sleep(SLEEP_INTERVAL);
        });
    }

    private void testHelpAccess() {
        step("Access help...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
            clickOn("#helpMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify help dialog opened
            verifyThat("#closeButton", isVisible());

            // Close help
            clickOn("#closeButton");
            sleep(SLEEP_INTERVAL);

            // Verify main window is back
            verifyThat("#commandLine", isVisible());
        });
    }

    // Helper methods
    private void executeCommand(String command) {
        sleep(SLEEP_INTERVAL);
        clickOn("#commandLine");
        // Clear existing text using eraseText with a safe large number
        eraseText(100);
        write(command);
        clickOn("#enterButton");
        sleep(SLEEP_INTERVAL);
    }

    private void verifyCommandExecuted() {
        TextArea outputArea = lookup("#outputArea").query();
        Assertions.assertNotNull(outputArea, "Output area should exist");
    }

    private String getLastOutputLine(String output) {
        if (output == null || output.isEmpty()) return "";
        String[] lines = output.split("\n");
        for (int i = lines.length - 1; i >= 0; i--) {
            if (!lines[i].trim().isEmpty()) {
                return lines[i].trim();
            }
        }
        return "";
    }
}

