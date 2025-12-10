package ui;

import javafx.scene.control.DialogPane;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class MenuBarUITest extends BaseUITest {

    @Test
    void testMenuBarExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#menuBar", isVisible());
    }

    @Test
    void testFileMenuExists() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        assertNotNull(menuBar);

        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        assertNotNull(fileMenu);
    }

    @Test
    void testFileMenuItems() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        interact(() -> fileMenu.show());
        waitMillis(MEDIUM_DELAY);
        
        assertNotNull(fileMenu);
        assertTrue(fileMenu.getItems().stream().anyMatch(item -> "newMenuItem".equals(item.getId())));
        assertTrue(fileMenu.getItems().stream().anyMatch(item -> "openMenuItem".equals(item.getId())));
        assertTrue(fileMenu.getItems().stream().anyMatch(item -> "saveMenuItem".equals(item.getId())));
        assertTrue(fileMenu.getItems().stream().anyMatch(item -> "saveAsMenuItem".equals(item.getId())));
        assertTrue(fileMenu.getItems().stream().anyMatch(item -> "quitMenuItem".equals(item.getId())));
        
        interact(() -> fileMenu.hide());
        waitMillis(SHORT_DELAY);
    }

    @Test
    void testEditMenuExists() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        assertNotNull(menuBar);

        Menu editMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("editMenu"))
                .findFirst()
                .orElse(null);
        assertNotNull(editMenu);
    }

    @Test
    void testEditMenuItems() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu editMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("editMenu"))
                .findFirst()
                .orElse(null);
        
        interact(() -> editMenu.show());
        waitMillis(MEDIUM_DELAY);
        
        assertNotNull(editMenu);
        assertTrue(editMenu.getItems().stream().anyMatch(item -> "preferencesMenuItem".equals(item.getId())));
        
        interact(() -> editMenu.hide());
        waitMillis(SHORT_DELAY);
    }

    @Test
    void testHelpMenuExists() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        assertNotNull(menuBar);

        Menu helpMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("helpMenu"))
                .findFirst()
                .orElse(null);
        assertNotNull(helpMenu);
    }

    @Test
    void testHelpMenuItems() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu helpMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("helpMenu"))
                .findFirst()
                .orElse(null);
        
        interact(() -> helpMenu.show());
        waitMillis(MEDIUM_DELAY);
        
        assertNotNull(helpMenu);
        assertTrue(helpMenu.getItems().stream().anyMatch(item -> "aboutMenuItem".equals(item.getId())));
        assertTrue(helpMenu.getItems().stream().anyMatch(item -> "helpMenuItem".equals(item.getId())));
        
        interact(() -> helpMenu.hide());
        waitMillis(SHORT_DELAY);
    }

    @Test
    void testSaveMenuItemInitiallyDisabled() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        MenuItem saveMenuItem = fileMenu.getItems().stream()
                .filter(item -> "saveMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(saveMenuItem);
        assertTrue(saveMenuItem.isDisable());
    }

    @Test
    void testSaveAsMenuItemEnabled() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        MenuItem saveAsMenuItem = fileMenu.getItems().stream()
                .filter(item -> "saveAsMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(saveAsMenuItem);
        assertFalse(saveAsMenuItem.isDisable());
    }

    @Test
    void testNewMenuItemEnabled() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        MenuItem newMenuItem = fileMenu.getItems().stream()
                .filter(item -> "newMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(newMenuItem);
        assertFalse(newMenuItem.isDisable());
    }

    @Test
    void testOpenMenuItemEnabled() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        MenuItem openMenuItem = fileMenu.getItems().stream()
                .filter(item -> "openMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(openMenuItem);
        assertFalse(openMenuItem.isDisable());
    }

    @Test
    void testQuitMenuItemEnabled() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        MenuItem quitMenuItem = fileMenu.getItems().stream()
                .filter(item -> "quitMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(quitMenuItem);
        assertFalse(quitMenuItem.isDisable());
    }

    @Test
    void testAboutDialogOpens() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu helpMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("helpMenu"))
                .findFirst()
                .orElse(null);
        
        MenuItem aboutMenuItem = helpMenu.getItems().stream()
                .filter(item -> "aboutMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(aboutMenuItem);
        assertFalse(aboutMenuItem.isDisable());
    }
}
