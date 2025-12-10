package ui;

import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ApplicationIntegrationUITest extends BaseUITest {

    @Test
    void testApplicationStartsCorrectly() {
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
    void testApplicationTitle() {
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
    void testPwdCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("pwd");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testMkdirCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir testdir");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("ls");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testCdCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir navtest");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("cd navtest");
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
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testTouchCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("touch testfile.txt");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("ls");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testLsCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("ls");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testRmCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("touch removeme.txt");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("rm removeme.txt");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testRmdirCommandExecution() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir removedir");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("rmdir removedir");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testCompleteWorkflow() {
        waitMillis(MEDIUM_DELAY);
        TextField commandLine = lookup("#commandLine").query();
        Button enterButton = lookup("#enterButton").query();
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir project");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("cd project");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("touch readme.txt");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("mkdir src");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("ls");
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
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("cd ..");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        interact(() -> {
            commandLine.clear();
            commandLine.setText("ls");
        });
        waitMillis(SHORT_DELAY);
        interact(() -> enterButton.fire());
        
        waitMillis(LONG_DELAY);
    }

    @Test
    void testLogAreaReceivesMessages() {
        waitMillis(MEDIUM_DELAY);
        TextArea logArea = lookup("#logArea").query();
        
        assertNotNull(logArea.getText());
        assertFalse(logArea.getText().isEmpty());
    }

    @Test
    void testMainWindowNotResizable() {
        waitMillis(MEDIUM_DELAY);
        Stage mainStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage)
                .map(w -> (Stage) w)
                .filter(Stage::isShowing)
                .findFirst()
                .orElse(null);
        
        assertNotNull(mainStage);
        assertFalse(mainStage.isResizable());
    }
}
