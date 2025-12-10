package ui;

import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class OutputAreaUITest extends BaseUITest {

    @Test
    void testOutputAreaScrollPaneExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#scrollPaneForOutput", isVisible());
    }

    @Test
    void testOutputAreaExists() {
        waitMillis(MEDIUM_DELAY);
        verifyThat("#outputArea", isVisible());
    }

    @Test
    void testOutputAreaIsTextArea() {
        waitMillis(MEDIUM_DELAY);
        TextArea outputArea = lookup("#outputArea").query();
        assertNotNull(outputArea);
    }

    @Test
    void testOutputAreaIsNotEditable() {
        waitMillis(MEDIUM_DELAY);
        TextArea outputArea = lookup("#outputArea").query();
        assertFalse(outputArea.isEditable());
    }

    @Test
    void testOutputAreaHasContent() {
        waitMillis(MEDIUM_DELAY);
        TextArea outputArea = lookup("#outputArea").query();
        assertNotNull(outputArea.getText());
    }

    @Test
    void testScrollPaneContainsTextArea() {
        waitMillis(MEDIUM_DELAY);
        ScrollPane scrollPane = lookup("#scrollPaneForOutput").query();
        assertNotNull(scrollPane);
        assertNotNull(scrollPane.getContent());
    }
}
