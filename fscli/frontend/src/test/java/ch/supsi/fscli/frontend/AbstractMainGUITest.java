package ch.supsi.fscli.frontend;

import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.testfx.framework.junit5.ApplicationTest;

import java.util.logging.Logger;

/**
 * Abstract base class for all GUI tests using TestFX.
 * Provides setup for headless mode and utility methods.
 */
public abstract class AbstractMainGUITest extends ApplicationTest {

    protected static final int SLEEP_INTERVAL = 100;
    protected static final Logger LOGGER = Logger.getAnonymousLogger();
    protected int stepNo;
    protected Stage primaryStage;

    @BeforeAll
    public static void setupSpec() {
        // Check for headless mode
        boolean headless = Boolean.getBoolean("headless");
        if (headless) {
            System.out.println("Running in headless mode...");
            System.setProperty("java.awt.headless", "true");
            System.setProperty("javafx.animation.framerate", "10");
            System.setProperty("testfx.headless", "true");
            System.setProperty("testfx.robot", "glass");
        }

        // Check for software renderer
        boolean swRenderer = Boolean.getBoolean("sw-renderer");
        if (swRenderer) {
            System.out.println("Using software renderer...");
            System.setProperty("prism.order", "sw");
            System.setProperty("prism.forceSW", "true");
            System.setProperty("prism.use.egl", "false");
            System.setProperty("prism.disableEGL", "true");
            System.setProperty("prism.forceGPU", "false");
        }

        // Check for monocle mode
        boolean monocle = Boolean.getBoolean("monocle");
        if (monocle) {
            System.out.println("Using Monocle...");
            System.setProperty("glass.platform", "monocle");
            System.setProperty("monocle.platform", "headless");
            System.setProperty("monocle.renderer", "software");
        }
    }

    /**
     * Execute a test step with logging
     */
    protected void step(final String step, final Runnable runnable) {
        ++stepNo;
        LOGGER.info("STEP " + stepNo + ": " + step);
        runnable.run();
        LOGGER.info("STEP " + stepNo + ": completed");
    }

    @Override
    public void start(final Stage stage) {
        this.primaryStage = stage;

        final MainFx main = new MainFx();
        try {
            main.start(stage);
        } catch (Exception e) {
            throw new RuntimeException("Failed to start application", e);
        }
        stage.toFront();
    }
}

