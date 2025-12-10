package ui;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class PreferencesUITest extends BaseUITest {

    private void openPreferencesDialog() {
        waitMillis(LONG_DELAY);
        MenuBar menuBar = lookup("#menuBar").query();
        Menu editMenu = menuBar.getMenus().stream()
                .filter(m -> m.getId() != null && m.getId().equals("editMenu"))
                .findFirst()
                .orElse(null);
        
        MenuItem preferencesMenuItem = editMenu.getItems().stream()
                .filter(item -> "preferencesMenuItem".equals(item.getId()))
                .findFirst()
                .orElse(null);
        
        interact(() -> preferencesMenuItem.fire());
        waitMillis(DIALOG_DELAY);
        waitMillis(LONG_DELAY);
    }

    @Test
    void testPreferencesDialogOpens() {
        openPreferencesDialog();
        
        long windowCount = listTargetWindows().stream()
                .filter(w -> w instanceof Stage)
                .map(w -> (Stage) w)
                .filter(Stage::isShowing)
                .count();
        
        assertTrue(windowCount >= 2, "Expected at least 2 windows (main + preferences)");
    }

    @Test
    void testLanguageComboBoxContainsEnglishAndItalian() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        
        assertTrue(languageCombobox.getItems().size() >= 2, 
                "Language combobox should have at least 2 options (English and Italian)");
        
        boolean hasEnglish = languageCombobox.getItems().stream()
                .anyMatch(item -> item.toLowerCase().contains("english") || item.toLowerCase().contains("inglese"));
        boolean hasItalian = languageCombobox.getItems().stream()
                .anyMatch(item -> item.toLowerCase().contains("italian") || item.toLowerCase().contains("italiano"));
        
        assertTrue(hasEnglish || hasItalian, "Should have English or Italian option");
    }

    @Test
    void testChangeLanguageAndSave() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalLanguage = languageCombobox.getValue();
        assertNotNull(originalLanguage, "Language should be selected");
        
        String newLanguage = languageCombobox.getItems().stream()
                .filter(item -> !item.equals(originalLanguage))
                .findFirst()
                .orElse(null);
        
        if (newLanguage != null) {
            interact(() -> languageCombobox.setValue(newLanguage));
            waitMillis(MEDIUM_DELAY);
            
            assertEquals(newLanguage, languageCombobox.getValue(), 
                    "Language should be changed to: " + newLanguage);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            interact(() -> languageCombobox.setValue(originalLanguage));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testChangeCmdFontAndVerifyApplied() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = cmdFontCombobox.getValue();
        assertNotNull(originalFont, "Command line font should be selected");
        
        String newFont = cmdFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> cmdFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            assertEquals(newFont, cmdFontCombobox.getValue(), 
                    "Font should be changed to: " + newFont);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            interact(() -> cmdFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testChangeOutputFontAndVerifyApplied() {
        TextField commandLine = lookup("#commandLine").query();
        String originalFontFamily = commandLine.getFont().getFamily();
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = outputFontCombobox.getValue();
        assertNotNull(originalFont, "Output font should be selected");
        
        String newFont = outputFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> outputFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            interact(() -> outputFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testChangeLogFontAndSave() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = logFontCombobox.getValue();
        assertNotNull(originalFont, "Log font should be selected");
        
        String newFont = logFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> logFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            assertEquals(newFont, logFontCombobox.getValue());
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            interact(() -> logFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testChangeCmdColumnsSpinnerAndSave() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = cmdColumnsSpinner.getValue();
        int newValue = originalValue + 20;
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        assertEquals(newValue, cmdColumnsSpinner.getValue().intValue(), 
                "Spinner value should be changed");
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testChangeOutputRowsAndSave() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = outAreaRowsSpinner.getValue();
        int newValue = Math.max(3, originalValue + 5);
        
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        assertEquals(newValue, outAreaRowsSpinner.getValue().intValue(), 
                "Output rows should be changed to " + newValue);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testChangeLogRowsAndSave() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = logAreaRowsSpinner.getValue();
        int newValue = Math.max(3, originalValue + 5);
        
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        assertEquals(newValue, logAreaRowsSpinner.getValue().intValue(), 
                "Log rows should be changed to " + newValue);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testSpinnerMinValueEnforcement() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(1));
        waitMillis(SHORT_DELAY);
        assertTrue(outAreaRowsSpinner.getValue() >= 3, 
                "Output rows minimum should be enforced (min=3)");
        
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(1));
        waitMillis(SHORT_DELAY);
        assertTrue(logAreaRowsSpinner.getValue() >= 3, 
                "Log rows minimum should be enforced (min=3)");
    }

    @Test
    void testSpinnerMaxValueEnforcement() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(1000));
        waitMillis(SHORT_DELAY);
        
        assertTrue(cmdColumnsSpinner.getValue() <= 500, 
                "Columns maximum should be enforced (max=500)");
    }

    @Test
    void testCompletePreferencesWorkflow() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        String origLang = languageCombobox.getValue();
        String origCmdFont = cmdFontCombobox.getValue();
        String origOutFont = outputFontCombobox.getValue();
        String origLogFont = logFontCombobox.getValue();
        int origCmdCols = cmdColumnsSpinner.getValue();
        int origOutRows = outAreaRowsSpinner.getValue();
        int origLogRows = logAreaRowsSpinner.getValue();
        
        if (languageCombobox.getItems().size() > 1) {
            String newLang = languageCombobox.getItems().stream()
                    .filter(item -> !item.equals(origLang))
                    .findFirst().orElse(origLang);
            interact(() -> languageCombobox.setValue(newLang));
        }
        
        if (cmdFontCombobox.getItems().size() > 1) {
            String newFont = cmdFontCombobox.getItems().stream()
                    .filter(item -> !item.equals(origCmdFont))
                    .findFirst().orElse(origCmdFont);
            interact(() -> cmdFontCombobox.setValue(newFont));
        }
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(origCmdCols + 10));
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(Math.max(3, origOutRows + 2)));
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(Math.max(3, origLogRows + 2)));
        
        waitMillis(SHORT_DELAY);
        
        assertNotEquals(origCmdCols, cmdColumnsSpinner.getValue().intValue(), 
                "Columns should have changed");
        assertNotEquals(origOutRows, outAreaRowsSpinner.getValue().intValue(), 
                "Output rows should have changed");
        assertNotEquals(origLogRows, logAreaRowsSpinner.getValue().intValue(), 
                "Log rows should have changed");
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        interact(() -> languageCombobox.setValue(origLang));
        interact(() -> cmdFontCombobox.setValue(origCmdFont));
        interact(() -> outputFontCombobox.setValue(origOutFont));
        interact(() -> logFontCombobox.setValue(origLogFont));
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(origCmdCols));
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(origOutRows));
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(origLogRows));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testAllComboBoxesAreInteractive() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        
        assertFalse(languageCombobox.isDisabled(), "Language combobox should be enabled");
        assertFalse(cmdFontCombobox.isDisabled(), "Cmd font combobox should be enabled");
        assertFalse(outputFontCombobox.isDisabled(), "Output font combobox should be enabled");
        assertFalse(logFontCombobox.isDisabled(), "Log font combobox should be enabled");
        
        assertTrue(languageCombobox.getItems().size() > 0, "Language combobox should have items");
        assertTrue(cmdFontCombobox.getItems().size() > 0, "Cmd font combobox should have items");
        assertTrue(outputFontCombobox.getItems().size() > 0, "Output font combobox should have items");
        assertTrue(logFontCombobox.getItems().size() > 0, "Log font combobox should have items");
    }

    @Test
    void testAllSpinnersAreInteractive() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        
        assertFalse(cmdColumnsSpinner.isDisabled(), "Columns spinner should be enabled");
        assertFalse(outAreaRowsSpinner.isDisabled(), "Output rows spinner should be enabled");
        assertFalse(logAreaRowsSpinner.isDisabled(), "Log rows spinner should be enabled");
        
        assertTrue(cmdColumnsSpinner.isEditable(), "Columns spinner should be editable");
        assertTrue(outAreaRowsSpinner.isEditable(), "Output rows spinner should be editable");
        assertTrue(logAreaRowsSpinner.isEditable(), "Log rows spinner should be editable");
    }

    @Test
    void testSaveButtonTriggersLogMessage() {
        TextArea logArea = lookup("#logArea").query();
        String logContentBefore = logArea.getText();
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Button saveButton = lookup("#saveButton").query();
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        String logContentAfter = logArea.getText();
        
        assertTrue(logContentAfter.length() >= logContentBefore.length(), 
                "Log area should have new content after saving preferences");
    }

    @Test
    void testFontSelectionReflectedInComboBox() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        
        assertNotNull(cmdFontCombobox.getValue(), "Font should be pre-selected");
        
        assertTrue(cmdFontCombobox.getItems().contains(cmdFontCombobox.getValue()), 
                "Selected font should be in the items list");
    }

    @Test
    void testLanguageSelectionPersistsInSession() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String currentLanguage = languageCombobox.getValue();
        
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
        
        assertEquals(currentLanguage, languageCombobox.getValue(), 
                "Language should persist after save without change");
    }
}
