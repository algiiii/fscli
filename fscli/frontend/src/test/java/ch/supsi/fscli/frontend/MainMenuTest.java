package ch.supsi.fscli.frontend;

import com.sun.javafx.scene.control.ContextMenuContent;
import com.sun.javafx.scene.control.MenuBarButton;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for menu bar functionality - File, Edit, Help menus
 */
public class MainMenuTest extends AbstractMainGUITest {

    @Test
    public void testMainSceneElementsVisible() {
        step("Verify main scene elements are visible...", () -> {
            verifyThat("#fileMenu", isVisible());
            verifyThat("#editMenu", isVisible());
            verifyThat("#helpMenu", isVisible());
            verifyThat("#commandLine", isVisible());
            verifyThat("#enterButton", isVisible());
            verifyThat("#outputArea", isVisible());
        });
    }

    @Test
    public void testFileMenu() {
        step("Test File menu...", () -> {
            // Verify file menu exists
            sleep(SLEEP_INTERVAL);
            Menu menu = lookup("#fileMenu").queryAs(MenuBarButton.class).menu;
            Assertions.assertTrue(menu.isVisible());
            Assertions.assertFalse(menu.isDisable());

            // Open the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");

            // Check New menu item
            MenuItem newMenuItem = lookup("#newMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(newMenuItem.isVisible());
            Assertions.assertFalse(newMenuItem.isDisable());

            // Check Open menu item
            MenuItem openMenuItem = lookup("#openMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(openMenuItem.isVisible());
            Assertions.assertFalse(openMenuItem.isDisable());

            // Check Save menu item
            MenuItem saveMenuItem = lookup("#saveMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(saveMenuItem.isVisible());

            // Check Save As menu item
            MenuItem saveAsMenuItem = lookup("#saveAsMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(saveAsMenuItem.isVisible());

            // Check Quit menu item
            MenuItem quitMenuItem = lookup("#quitMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(quitMenuItem.isVisible());
            Assertions.assertFalse(quitMenuItem.isDisable());

            // Close the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#fileMenu");
        });
    }

    @Test
    public void testEditMenu() {
        step("Test Edit menu...", () -> {
            // Verify edit menu exists
            sleep(SLEEP_INTERVAL);
            Menu menu = lookup("#editMenu").queryAs(MenuBarButton.class).menu;
            Assertions.assertTrue(menu.isVisible());
            Assertions.assertFalse(menu.isDisable());

            // Open the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");

            // Check Preferences menu item
            MenuItem preferencesMenuItem = lookup("#preferencesMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(preferencesMenuItem.isVisible());
            Assertions.assertFalse(preferencesMenuItem.isDisable());

            // Close the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
        });
    }

    @Test
    public void testHelpMenu() {
        step("Test Help menu...", () -> {
            // Verify help menu exists
            sleep(SLEEP_INTERVAL);
            Menu menu = lookup("#helpMenu").queryAs(MenuBarButton.class).menu;
            Assertions.assertTrue(menu.isVisible());
            Assertions.assertFalse(menu.isDisable());

            // Open the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");

            // Check About menu item
            MenuItem aboutMenuItem = lookup("#aboutMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(aboutMenuItem.isVisible());
            Assertions.assertFalse(aboutMenuItem.isDisable());

            // Check Help menu item
            MenuItem helpMenuItem = lookup("#helpMenuItem").queryAs(ContextMenuContent.MenuItemContainer.class).getItem();
            Assertions.assertTrue(helpMenuItem.isVisible());
            Assertions.assertFalse(helpMenuItem.isDisable());

            // Close the menu
            sleep(SLEEP_INTERVAL);
            clickOn("#helpMenu");
        });
    }

    @Test
    public void testWindowTitle() {
        step("Verify window title...", () -> {
            Assertions.assertTrue(primaryStage.getTitle().contains("Filesystem") ||
                    primaryStage.getTitle().contains("FSCLI") ||
                    primaryStage.getTitle().contains("Files System"));
        });
    }
}

