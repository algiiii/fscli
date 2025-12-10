package ui;

import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExitConfirmationUITest extends BaseUITest {

    @Test
    void testQuitMenuItemExists() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        MenuItem quitMenuItem = fileMenu.getItems().stream()
                .filter(item -> "quitMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        assertNotNull(quitMenuItem);
        assertFalse(quitMenuItem.isDisable());
    }

    @Test
    void testWindowExists() {
        waitMillis(MEDIUM_DELAY);
        Stage mainStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage)
                .map(w -> (Stage) w)
                .filter(Stage::isShowing)
                .findFirst()
                .orElse(null);
        
        assertNotNull(mainStage);
        assertTrue(mainStage.isShowing());
    }

    @Test
    void testMainStageHasTitle() {
        waitMillis(MEDIUM_DELAY);
        Stage mainStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage)
                .map(w -> (Stage) w)
                .filter(Stage::isShowing)
                .findFirst()
                .orElse(null);
        
        assertNotNull(mainStage);
        assertNotNull(mainStage.getTitle());
        assertFalse(mainStage.getTitle().isEmpty());
    }

    @Test
    void testQuitMenuItemHasCorrectId() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu fileMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("fileMenu"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(fileMenu);
        
        boolean hasQuitMenuItem = fileMenu.getItems().stream()
                .anyMatch(item -> "quitMenuItem".equals(item.getId()));
        
        assertTrue(hasQuitMenuItem);
    }
}
