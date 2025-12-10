package ui;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;
import static org.testfx.api.FxAssert.verifyThat;
import static org.testfx.matcher.base.NodeMatchers.isVisible;

public class PreferencesUITest extends BaseUITest {

    private static final String USER_HOME = System.getProperty("user.home");
    private static final String PREF_DIR = ".customFileSystem";
    private static final String PREF_FILE = "preferences.properties";

    private Path getPreferencesFilePath() {
        return Path.of(USER_HOME, PREF_DIR, PREF_FILE);
    }

    private Properties readPreferencesFile() {
        Properties props = new Properties();
        Path prefPath = getPreferencesFilePath();
        if (Files.exists(prefPath)) {
            try (FileInputStream fis = new FileInputStream(prefPath.toFile())) {
                props.load(fis);
            } catch (IOException e) {
                fail("Failed to read preferences file: " + e.getMessage());
            }
        }
        return props;
    }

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

    private void closePreferencesDialog() {
        Stage preferencesStage = listTargetWindows().stream()
                .filter(w -> w instanceof Stage)
                .map(w -> (Stage) w)
                .filter(Stage::isShowing)
                .filter(s -> s.getTitle() != null && 
                        (s.getTitle().contains("Preferences") || s.getTitle().contains("Preferenze")))
                .findFirst()
                .orElse(null);
        
        if (preferencesStage != null) {
            interact(() -> preferencesStage.close());
            waitMillis(MEDIUM_DELAY);
        }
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
    }

    @Test
    void testLanguageChangeSavedToFile() {
        Properties beforeProps = readPreferencesFile();
        String originalLanguageTag = beforeProps.getProperty("language-tag", "en-EN");
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> languageCombobox = lookup("#languageCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalSelection = languageCombobox.getValue();
        
        String newLanguage = languageCombobox.getItems().stream()
                .filter(item -> !item.equals(originalSelection))
                .findFirst()
                .orElse(null);
        
        if (newLanguage != null) {
            interact(() -> languageCombobox.setValue(newLanguage));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            Properties afterProps = readPreferencesFile();
            String savedLanguageTag = afterProps.getProperty("language-tag");
            
            assertNotNull(savedLanguageTag, "Language tag should be saved in preferences file");
            assertNotEquals(originalLanguageTag, savedLanguageTag, 
                    "Language tag in file should have changed");
            
            interact(() -> languageCombobox.setValue(originalSelection));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testCmdFontSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = cmdFontCombobox.getValue();
        
        String newFont = cmdFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> cmdFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            Properties afterProps = readPreferencesFile();
            String savedFont = afterProps.getProperty("cmdLine-font");
            
            assertEquals(newFont, savedFont, 
                    "Command line font should be saved in preferences file");
            
            interact(() -> cmdFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testOutputFontSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = outputFontCombobox.getValue();
        
        String newFont = outputFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> outputFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            Properties afterProps = readPreferencesFile();
            String savedFont = afterProps.getProperty("outArea-font");
            
            assertEquals(newFont, savedFont, 
                    "Output area font should be saved in preferences file");
            
            interact(() -> outputFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testLogFontSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = logFontCombobox.getValue();
        
        String newFont = logFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> logFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            Properties afterProps = readPreferencesFile();
            String savedFont = afterProps.getProperty("logArea-font");
            
            assertEquals(newFont, savedFont, 
                    "Log area font should be saved in preferences file");
            
            interact(() -> logFontCombobox.setValue(originalFont));
            interact(() -> saveButton.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testCmdColumnsSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = cmdColumnsSpinner.getValue();
        int newValue = originalValue + 25;
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        Properties afterProps = readPreferencesFile();
        String savedColumns = afterProps.getProperty("cmdLine-columns-num");
        
        assertEquals(String.valueOf(newValue), savedColumns, 
                "Command line columns should be saved in preferences file");
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testOutputRowsSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = outAreaRowsSpinner.getValue();
        int newValue = Math.max(3, originalValue + 5);
        
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        Properties afterProps = readPreferencesFile();
        String savedRows = afterProps.getProperty("outArea-visibleLines-num");
        
        assertEquals(String.valueOf(newValue), savedRows, 
                "Output area rows should be saved in preferences file");
        
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testLogRowsSavedToFile() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = logAreaRowsSpinner.getValue();
        int newValue = Math.max(3, originalValue + 5);
        
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(newValue));
        waitMillis(SHORT_DELAY);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        Properties afterProps = readPreferencesFile();
        String savedRows = afterProps.getProperty("logArea-visibleLines-num");
        
        assertEquals(String.valueOf(newValue), savedRows, 
                "Log area rows should be saved in preferences file");
        
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(originalValue));
        interact(() -> saveButton.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testPreferencesFileExists() {
        Path prefPath = getPreferencesFilePath();
        assertTrue(Files.exists(prefPath), 
                "Preferences file should exist at: " + prefPath);
    }

    @Test
    void testPreferencesFileHasAllRequiredKeys() {
        Properties props = readPreferencesFile();
        
        assertNotNull(props.getProperty("language-tag"), 
                "Preferences file should contain 'language-tag'");
        assertNotNull(props.getProperty("cmdLine-columns-num"), 
                "Preferences file should contain 'cmdLine-columns-num'");
        assertNotNull(props.getProperty("outArea-visibleLines-num"), 
                "Preferences file should contain 'outArea-visibleLines-num'");
        assertNotNull(props.getProperty("logArea-visibleLines-num"), 
                "Preferences file should contain 'logArea-visibleLines-num'");
        assertNotNull(props.getProperty("cmdLine-font"), 
                "Preferences file should contain 'cmdLine-font'");
        assertNotNull(props.getProperty("outArea-font"), 
                "Preferences file should contain 'outArea-font'");
        assertNotNull(props.getProperty("logArea-font"), 
                "Preferences file should contain 'logArea-font'");
    }

    @Test
    void testPreferencesLoadedFromFileOnDialogOpen() {
        Properties fileProps = readPreferencesFile();
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        
        String fileCmdColumns = fileProps.getProperty("cmdLine-columns-num");
        String fileOutRows = fileProps.getProperty("outArea-visibleLines-num");
        String fileLogRows = fileProps.getProperty("logArea-visibleLines-num");
        
        if (fileCmdColumns != null) {
            assertEquals(Integer.parseInt(fileCmdColumns), cmdColumnsSpinner.getValue().intValue(),
                    "Command columns in UI should match preferences file");
        }
        
        if (fileOutRows != null) {
            assertEquals(Integer.parseInt(fileOutRows), outAreaRowsSpinner.getValue().intValue(),
                    "Output rows in UI should match preferences file");
        }
        
        if (fileLogRows != null) {
            assertEquals(Integer.parseInt(fileLogRows), logAreaRowsSpinner.getValue().intValue(),
                    "Log rows in UI should match preferences file");
        }
    }

    @Test
    void testFontsLoadedFromFileOnDialogOpen() {
        Properties fileProps = readPreferencesFile();
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        
        String fileCmdFont = fileProps.getProperty("cmdLine-font");
        String fileOutFont = fileProps.getProperty("outArea-font");
        String fileLogFont = fileProps.getProperty("logArea-font");
        
        if (fileCmdFont != null) {
            assertEquals(fileCmdFont, cmdFontCombobox.getValue(),
                    "Command font in UI should match preferences file");
        }
        
        if (fileOutFont != null) {
            assertEquals(fileOutFont, outputFontCombobox.getValue(),
                    "Output font in UI should match preferences file");
        }
        
        if (fileLogFont != null) {
            assertEquals(fileLogFont, logFontCombobox.getValue(),
                    "Log font in UI should match preferences file");
        }
    }

    @Test
    void testSaveAndReopenDialogShowsSavedValues() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        int originalValue = cmdColumnsSpinner.getValue();
        int testValue = 42;
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(testValue));
        waitMillis(SHORT_DELAY);
        
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        closePreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Spinner<Integer> reopenedSpinner = lookup("#cmdColumnsSpinner").query();
        assertEquals(testValue, reopenedSpinner.getValue().intValue(),
                "After reopening dialog, saved value should be displayed");
        
        interact(() -> reopenedSpinner.getValueFactory().setValue(originalValue));
        Button saveBtn = lookup("#saveButton").query();
        interact(() -> saveBtn.fire());
        waitMillis(MEDIUM_DELAY);
    }

    @Test
    void testSaveAndReopenDialogShowsSavedFont() {
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        Button saveButton = lookup("#saveButton").query();
        
        String originalFont = cmdFontCombobox.getValue();
        
        String newFont = cmdFontCombobox.getItems().stream()
                .filter(item -> !item.equals(originalFont))
                .findFirst()
                .orElse(null);
        
        if (newFont != null) {
            interact(() -> cmdFontCombobox.setValue(newFont));
            waitMillis(SHORT_DELAY);
            
            interact(() -> saveButton.fire());
            waitMillis(LONG_DELAY);
            
            closePreferencesDialog();
            waitMillis(MEDIUM_DELAY);
            
            openPreferencesDialog();
            waitMillis(MEDIUM_DELAY);
            
            ComboBox<String> reopenedCombobox = lookup("#cmdFontCombobox").query();
            assertEquals(newFont, reopenedCombobox.getValue(),
                    "After reopening dialog, saved font should be displayed");
            
            interact(() -> reopenedCombobox.setValue(originalFont));
            Button saveBtn = lookup("#saveButton").query();
            interact(() -> saveBtn.fire());
            waitMillis(MEDIUM_DELAY);
        }
    }

    @Test
    void testCompleteWorkflowWithFileVerification() {
        Properties beforeProps = readPreferencesFile();
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        ComboBox<String> cmdFontCombobox = lookup("#cmdFontCombobox").query();
        ComboBox<String> outputFontCombobox = lookup("#outputFontCombobox").query();
        ComboBox<String> logFontCombobox = lookup("#logFontCombobox").query();
        Spinner<Integer> cmdColumnsSpinner = lookup("#cmdColumnsSpinner").query();
        Spinner<Integer> outAreaRowsSpinner = lookup("#outAreaRowsSpinner").query();
        Spinner<Integer> logAreaRowsSpinner = lookup("#logAreaRowsSpinner").query();
        Button saveButton = lookup("#saveButton").query();
        
        String origCmdFont = cmdFontCombobox.getValue();
        String origOutFont = outputFontCombobox.getValue();
        String origLogFont = logFontCombobox.getValue();
        int origCmdCols = cmdColumnsSpinner.getValue();
        int origOutRows = outAreaRowsSpinner.getValue();
        int origLogRows = logAreaRowsSpinner.getValue();
        
        int testCmdCols = 100;
        int testOutRows = 10;
        int testLogRows = 8;
        
        interact(() -> cmdColumnsSpinner.getValueFactory().setValue(testCmdCols));
        interact(() -> outAreaRowsSpinner.getValueFactory().setValue(testOutRows));
        interact(() -> logAreaRowsSpinner.getValueFactory().setValue(testLogRows));
        
        String newCmdFont = cmdFontCombobox.getItems().stream()
                .filter(item -> !item.equals(origCmdFont))
                .findFirst().orElse(origCmdFont);
        interact(() -> cmdFontCombobox.setValue(newCmdFont));
        
        waitMillis(SHORT_DELAY);
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        Properties afterProps = readPreferencesFile();
        
        assertEquals(String.valueOf(testCmdCols), afterProps.getProperty("cmdLine-columns-num"),
                "Columns should be saved to file");
        assertEquals(String.valueOf(testOutRows), afterProps.getProperty("outArea-visibleLines-num"),
                "Output rows should be saved to file");
        assertEquals(String.valueOf(testLogRows), afterProps.getProperty("logArea-visibleLines-num"),
                "Log rows should be saved to file");
        assertEquals(newCmdFont, afterProps.getProperty("cmdLine-font"),
                "Command font should be saved to file");
        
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
    void testSaveButtonTriggersLogMessage() {
        TextArea logArea = lookup("#logArea").query();
        String logContentBefore = logArea.getText();
        int linesBefore = logContentBefore.split("\n").length;
        
        openPreferencesDialog();
        waitMillis(MEDIUM_DELAY);
        
        Button saveButton = lookup("#saveButton").query();
        interact(() -> saveButton.fire());
        waitMillis(LONG_DELAY);
        
        String logContentAfter = logArea.getText();
        int linesAfter = logContentAfter.split("\n").length;
        
        assertTrue(linesAfter > linesBefore || logContentAfter.length() > logContentBefore.length(), 
                "Log area should have new content after saving preferences");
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
}
