package ui;

import ch.supsi.fscli.frontend.MainFx;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.stage.Stage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.testfx.api.FxToolkit;
import org.testfx.framework.junit5.ApplicationTest;

import java.util.concurrent.TimeoutException;

public abstract class BaseUITest extends ApplicationTest {

    protected static final long SHORT_DELAY = 300;
    protected static final long MEDIUM_DELAY = 500;
    protected static final long LONG_DELAY = 1000;
    protected static final long DIALOG_DELAY = 1500;

    @BeforeAll
    public static void setupTestFx() {
        System.setProperty("testfx.robot", "glass");
    }

    @Override
    public void start(Stage stage) throws Exception {
        MainFx app = new MainFx();
        app.start(stage);
    }

    @BeforeEach
    public void waitForStartup() {
        waitMillis(MEDIUM_DELAY);
    }

    @AfterEach
    public void tearDown() throws TimeoutException {
        waitMillis(SHORT_DELAY);
        FxToolkit.hideStage();
        release(new KeyCode[]{});
        release(new MouseButton[]{});
        waitMillis(SHORT_DELAY);
    }

    protected void waitMillis(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
