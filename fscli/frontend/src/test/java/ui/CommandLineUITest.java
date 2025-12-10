package ui;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class CommandLineUITest extends BaseUITest {

    @Test
    void testCommandLineExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#HBox_cli", isVisible());
    }

    @Test
    void testCommandLineLabelExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#commandLineLabel", isVisible());
    }

    @Test
    void testCommandLineLabelHasText() {
        waitMillis(MEDIUM_DELAY);
        Label label = lookup("#commandLineLabel").query();
        assertNotNull(label);
        assertNotNull(label.getText());
        assertFalse(label.getText().isEmpty());
    }

    @Test
    void testCommandLineTextFieldExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#commandLine", isVisible());
    }

    @Test
    void testEnterButtonExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#enterButton", isVisible());
    }

    @Test
    void testEnterButtonHasText() {
        waitMillis(MEDIUM_DELAY);
        Button enterButton = lookup("#enterButton").query();
        assertNotNull(enterButton);
        assertNotNull(enterButton.getText());
        assertFalse(enterButton.getText().isEmpty());
    }

    @Test
    void testCommandLineTextFieldIsEditable() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        assertTrue(commandLine.isEditable());
    }

    @Test
    void testEnterButtonIsEnabled() {
        waitMillis(MEDIUM_DELAY);
        Button enterButton = lookup("#enterButton").query();
        assertFalse(enterButton.isDisabled());
    }

    @Test
    void testTypeCommand() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        interact(() -> {
            commandLine.clear();
            commandLine.requestFocus();
        });
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> commandLine.setText("ls -la"));
        waitMillis(SHORT_DELAY);
        
        assertEquals("ls -la", commandLine.getText());
    }

    @Test
    void testClearCommandLine() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        interact(() -> {
            commandLine.clear();
            commandLine.setText("test command");
        });
        waitMillis(SHORT_DELAY);
        
        assertEquals("test command", commandLine.getText());
        
        interact(() -> commandLine.clear());
        waitMillis(SHORT_DELAY);
        assertEquals("", commandLine.getText());
    }

    @Test
    void testEnterButtonClick() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("pwd");
        });
        waitMillis(SHORT_DELAY);
        
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        assertNotNull(commandLine);
    }

    @Test
    void testMultipleCommands() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir test");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("cd test");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("pwd");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        assertNotNull(commandLine);
    }
}
