package ui;

import javafx.scene.control.Button;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class HelpDialogUITest extends BaseUITest {

    private void openHelpDialog() {
        waitMillis(MEDIUM_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu helpMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("helpMenu"))
                .findFirst()
                .orElse(null);
        
        MenuItem helpMenuItem = helpMenu.getItems().stream()
                .filter(item -> "helpMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        interact(() -> helpMenuItem.fire());
        waitMillis(DIALOG_DELAY);
    }

    @Test
    void testHelpDialogOpens() {
        openHelpDialog();
        
        Stage helpStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage && ((Stage) w).getTitle() != null)
                .map(w -> (Stage) w)
                .filter(s -> s.getTitle().toLowerCase().contains("help") || s.getTitle().toLowerCase().contains("guida"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(helpStage);
        assertTrue(helpStage.isShowing());
    }

    @Test
    void testHelpDialogHasCloseButton() {
        openHelpDialog();
        waitMillis(MEDIUM_DELAY);
        
        verifyThat("#closeButton", isVisible());
    }

    @Test
    void testCloseButtonHasText() {
        openHelpDialog();
        waitMillis(MEDIUM_DELAY);
        
        Button closeButton = lookup("#closeButton").query();
        assertNotNull(closeButton);
        assertNotNull(closeButton.getText());
        assertFalse(closeButton.getText().isEmpty());
    }

    @Test
    void testCloseButtonIsEnabled() {
        openHelpDialog();
        waitMillis(MEDIUM_DELAY);
        
        Button closeButton = lookup("#closeButton").query();
        assertFalse(closeButton.isDisabled());
    }

    @Test
    void testCloseButtonClosesHelpDialog() {
        openHelpDialog();
        waitMillis(MEDIUM_DELAY);
        
        clickOn("#closeButton");
        waitMillis(MEDIUM_DELAY);
        
        long helpWindowsCount = listTargetWindows().stream()
                .filter(w -> w instanceof Stage && ((Stage) w).getTitle() != null)
                .map(w -> (Stage) w)
                .filter(s -> s.getTitle().toLowerCase().contains("help") || s.getTitle().toLowerCase().contains("guida"))
                .filter(Stage::isShowing)
                .count();
        
        assertEquals(0, helpWindowsCount);
    }

    @Test
    void testHelpDialogIsResizable() {
        openHelpDialog();
        
        Stage helpStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage && ((Stage) w).getTitle() != null)
                .map(w -> (Stage) w)
                .filter(s -> s.getTitle().toLowerCase().contains("help") || s.getTitle().toLowerCase().contains("guida"))
                .findFirst()
                .orElse(null);
        
        assertNotNull(helpStage);
        assertTrue(helpStage.isResizable());
    }
}
