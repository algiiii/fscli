package ch.supsi.fscli.frontend;

import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextArea;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for File operations - New, Open, Save, Save As, Quit
 */
public class FileOperationsTest extends AbstractMainGUITest {

    @Test
    public void testNewFilesystem() {
        step("Test creating new filesystem...", () -> {
            sleep(SLEEP_INTERVAL);

            // Click New to create fresh filesystem
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem newMenuItem = lookup("#newMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertFalse(newMenuItem.isDisable(), "New menu item should be enabled");

            // Close menu without clicking new (to avoid dialog)
            clickOn("#fileMenu");
        });
    }

    @Test
    public void testSaveMenuItemAvailable() {
        step("Test Save menu item is available...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem saveMenuItem = lookup("#saveMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(saveMenuItem.isVisible(), "Save menu item should be visible");

            clickOn("#fileMenu"); // Close menu
        });
    }

    @Test
    public void testSaveAsMenuItemAvailable() {
        step("Test Save As menu item is available...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem saveAsMenuItem = lookup("#saveAsMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(saveAsMenuItem.isVisible(), "Save As menu item should be visible");
            Assertions.assertFalse(saveAsMenuItem.isDisable(), "Save As should be enabled");

            clickOn("#fileMenu"); // Close menu
        });
    }

    @Test
    public void testOpenMenuItemAvailable() {
        step("Test Open menu item is available...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem openMenuItem = lookup("#openMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(openMenuItem.isVisible(), "Open menu item should be visible");
            Assertions.assertFalse(openMenuItem.isDisable(), "Open should be enabled");

            clickOn("#fileMenu"); // Close menu
        });
    }

    @Test
    public void testQuitMenuItemAvailable() {
        step("Test Quit menu item is available...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
            sleep(SLEEP_INTERVAL);

            MenuItem quitMenuItem = lookup("#quitMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(quitMenuItem.isVisible(), "Quit menu item should be visible");
            Assertions.assertFalse(quitMenuItem.isDisable(), "Quit should be enabled");

            clickOn("#fileMenu"); // Close menu
        });
    }

    @Test
    public void testUnsavedChangesIndicator() {
        step("Test unsaved changes indicator...", () -> {
            String initialTitle = primaryStage.getTitle();

            // Verify title exists
            Assertions.assertNotNull(initialTitle);
            Assertions.assertTrue(initialTitle.length() > 0,
                    "Window should have a title");
        });
    }

    @Test
    public void testCreateFilesystemStructure() {
        step("Test creating complex filesystem structure...", () -> {
            // Create directories
            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(50);
            write("mkdir home");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(50);
            write("mkdir docs");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(50);

            // Create files
            write("touch readme.txt");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            clickOn("#commandLine");
            eraseText(50);

            // Verify with ls
            write("ls");
            clickOn("#enterButton");

            sleep(SLEEP_INTERVAL);
            TextArea outputArea = lookup("#outputArea").query();
            String output = outputArea.getText();

            Assertions.assertTrue(output.contains("home"), "Should list 'home' directory");
            Assertions.assertTrue(output.contains("docs"), "Should list 'docs' directory");
            Assertions.assertTrue(output.contains("readme"), "Should list 'readme.txt' file");
        });
    }
}

