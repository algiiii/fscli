package ui;

import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class LogAreaUITest extends BaseUITest {

    @Test
    void testLogAreaScrollPaneExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#scrollPaneForLog", isVisible());
    }

    @Test
    void testLogAreaExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#logArea", isVisible());
    }

    @Test
    void testLogAreaIsTextArea() {
        waitMillis(MEDIUM_DELAY);
        TextArea logArea = lookup("#logArea").query();
        assertNotNull(logArea);
    }

    @Test
    void testLogAreaIsNotEditable() {
        waitMillis(MEDIUM_DELAY);
        TextArea logArea = lookup("#logArea").query();
        assertFalse(logArea.isEditable());
    }

    @Test
    void testLogAreaHasInitialContent() {
        waitMillis(MEDIUM_DELAY);
        TextArea logArea = lookup("#logArea").query();
        assertNotNull(logArea.getText());
        assertFalse(logArea.getText().isEmpty());
    }

    @Test
    void testScrollPaneContainsTextArea() {
        waitMillis(MEDIUM_DELAY);
        ScrollPane scrollPane = lookup("#scrollPaneForLog").query();
        assertNotNull(scrollPane);
        assertNotNull(scrollPane.getContent());
    }
}
