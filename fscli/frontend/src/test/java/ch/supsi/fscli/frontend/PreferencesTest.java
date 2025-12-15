package ch.supsi.fscli.frontend;

import com.sun.javafx.scene.control.ContextMenuContent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Spinner;
import javafx.stage.Stage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.*;

/**
 * Tests for Preferences dialog - font settings, language, etc.
 */
public class PreferencesTest extends AbstractMainGUITest {

    @Test
    public void testOpenPreferencesDialog() {
        step("Open Preferences dialog...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify preferences window opened
            // Look for elements that should be in preferences dialog
            verifyThat("#languageCombobox", isVisible());
        });
    }

    @Test
    public void testLanguageComboboxVisible() {
        step("Test language combobox in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify language combobox exists and is enabled
            ComboBox<?> languageCombobox = lookup("#languageCombobox").query();
            Assertions.assertNotNull(languageCombobox);
            Assertions.assertFalse(languageCombobox.isDisabled());
        });
    }

    @Test
    public void testFontComboboxesVisible() {
        step("Test font comboboxes in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Command line font combobox
            ComboBox<?> cmdFontCombobox = lookup("#cmdFontCombobox").query();
            Assertions.assertNotNull(cmdFontCombobox);
            Assertions.assertFalse(cmdFontCombobox.isDisabled());

            // Output font combobox
            ComboBox<?> outputFontCombobox = lookup("#outputFontCombobox").query();
            Assertions.assertNotNull(outputFontCombobox);
            Assertions.assertFalse(outputFontCombobox.isDisabled());

            // Log font combobox
            ComboBox<?> logFontCombobox = lookup("#logFontCombobox").query();
            Assertions.assertNotNull(logFontCombobox);
            Assertions.assertFalse(logFontCombobox.isDisabled());
        });
    }

    @Test
    public void testSpinnersVisible() {
        step("Test spinners in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Columns spinner
            Spinner<?> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
            Assertions.assertNotNull(cmdColumnsSpinner);

            // Output rows spinner
            Spinner<?> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
            Assertions.assertNotNull(outAreaRowsSpinner);

            // Log rows spinner
            Spinner<?> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
            Assertions.assertNotNull(logAreaRowsSpinner);
        });
    }

    @Test
    public void testSaveButtonVisible() {
        step("Test save button in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Save button
            Button saveButton = lookup("#saveButton").query();
            Assertions.assertNotNull(saveButton);
            Assertions.assertFalse(saveButton.isDisabled());
            // Button text can be "Save" (English) or "Salva" (Italian)
            String buttonText = saveButton.getText().toLowerCase();
            Assertions.assertTrue(buttonText.contains("save") || buttonText.contains("salva"),
                    "Save button should have save/salva text");
        });
    }

    @Test
    public void testChangeLanguage() {
        step("Test changing language in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Click on language combobox
            clickOn("#languageCombobox");
            sleep(SLEEP_INTERVAL);

            // The combobox should have items - just verify it's clickable
            ComboBox<?> languageCombobox = lookup("#languageCombobox").query();
            Assertions.assertTrue(languageCombobox.getItems().size() > 0,
                    "Language combobox should have items");
        });
    }

    @Test
    public void testChangeFontSelection() {
        step("Test changing font in preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Click on command font combobox
            clickOn("#cmdFontCombobox");
            sleep(SLEEP_INTERVAL);

            ComboBox<?> cmdFontCombobox = lookup("#cmdFontCombobox").query();
            Assertions.assertTrue(cmdFontCombobox.getItems().size() > 0,
                    "Font combobox should have font items");
        });
    }

    @Test
    public void testSavePreferences() {
        step("Test saving preferences...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Click save button
            clickOn("#saveButton");

            sleep(SLEEP_INTERVAL);
            // Preferences should be saved (dialog might close or show confirmation)
        });
    }

    @Test
    public void testPreferencesLabelsVisible() {
        step("Test that all preference labels are visible...", () -> {
            sleep(SLEEP_INTERVAL);
            clickOn("#editMenu");
            clickOn("#preferencesMenuItem");

            sleep(SLEEP_INTERVAL * 2);

            // Verify section labels exist
            verifyThat("#languageSectionLabel", isVisible());
            verifyThat("#cmdLineSectionLabel", isVisible());
            verifyThat("#outAreaSectionLabel", isVisible());
            verifyThat("#logAreaSectionLabel", isVisible());
        });
    }
}

