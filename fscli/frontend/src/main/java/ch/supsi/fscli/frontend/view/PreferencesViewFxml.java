package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.service.ILogService;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.LinkedHashMap;
import java.util.Map;

public class PreferencesViewFxml {

    private final ILogService logService;
    private final II18nService i18n;
    private final IPreferencesController preferencesController;

    private final Map<String, String> availableLanguages = new LinkedHashMap<>();

    @FXML
    private Label languageSectionLabel;
    @FXML
    private Label languageLabel;
    @FXML
    private ComboBox<String> languageCombobox;
    @FXML
    private Label cmdLineSectionLabel;
    @FXML
    private Label cmdFontLabel;
    @FXML
    private Label cmdColumnsLabel;
    @FXML
    private Label outAreaSectionLabel;
    @FXML
    private Label outputFontLabel;
    @FXML
    private Label outAreaRowsLabel;
    @FXML
    private Label logAreaSectionLabel;
    @FXML
    private Label logFontLabel;
    @FXML
    private Label logAreaRowsLabel;

    @FXML
    private ComboBox<String> cmdFontCombobox;

    @FXML
    private ComboBox<String> outputFontCombobox;

    @FXML
    private ComboBox<String> logFontCombobox;

    @FXML
    private Spinner<Integer> cmdColumnsSpinner;

    @FXML
    private Spinner<Integer> outAreaRowsSpinner;

    @FXML
    private Spinner<Integer> logAreaRowsSpinner;

    @FXML
    private Button saveButton;

    @Inject
    public PreferencesViewFxml(ILogService logService,
                               II18nService i18n,
                               IPreferencesController preferencesController) {
        this.logService = logService;
        this.i18n = i18n;
        this.preferencesController = preferencesController;
    }

    @FXML
    public void initialize() {
        initializeLanguages();
        applyTranslations();

        cmdFontCombobox.getItems().addAll(Font.getFamilies());
        outputFontCombobox.getItems().addAll(Font.getFamilies());
        logFontCombobox.getItems().addAll(Font.getFamilies());

        cmdFontCombobox.setValue(preferencesController.getPreference("cmdLine-font").toString());
        outputFontCombobox.setValue(preferencesController.getPreference("outArea-font").toString());
        logFontCombobox.setValue(preferencesController.getPreference("logArea-font").toString());

        initializeSpinners();
    }

    private void initializeLanguages() {
        availableLanguages.put("en_EN", i18n.get("language.en_EN"));
        availableLanguages.put("it_IT", i18n.get("language.it_IT"));

        languageCombobox.getItems().addAll(availableLanguages.values());

        String currentTag = preferencesController.getPreference("language-tag").toString().replace("-", "_");
        String displayName = availableLanguages.getOrDefault(currentTag, availableLanguages.get("en_EN"));
        languageCombobox.setValue(displayName);
    }

    private void applyTranslations() {
        languageSectionLabel.setText(i18n.get("preferences.language"));
        languageLabel.setText(i18n.get("preferences.language") + ":");
        cmdLineSectionLabel.setText(i18n.get("preferences.cmdLine.title"));
        cmdFontLabel.setText(i18n.get("preferences.cmdLine.font"));
        cmdColumnsLabel.setText(i18n.get("preferences.cmdLine.columns"));
        outAreaSectionLabel.setText(i18n.get("preferences.outArea.title"));
        outputFontLabel.setText(i18n.get("preferences.outArea.font"));
        outAreaRowsLabel.setText(i18n.get("preferences.outArea.rows"));
        logAreaSectionLabel.setText(i18n.get("preferences.logArea.title"));
        logFontLabel.setText(i18n.get("preferences.logArea.font"));
        logAreaRowsLabel.setText(i18n.get("preferences.logArea.rows"));
        saveButton.setText(i18n.get("preferences.save"));
    }

    private void initializeSpinners() {
        // Command Line Columns Spinner (min: 1, max: 500)
        SpinnerValueFactory<Integer> cmdColumnsFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 80);
        cmdColumnsSpinner.setValueFactory(cmdColumnsFactory);

        int cmdColumns = getIntPreference("cmdLine-columns-num", 80, 1, 500);
        cmdColumnsSpinner.getValueFactory().setValue(cmdColumns);

        // Output Area Rows Spinner (min: 3, max: 100)
        SpinnerValueFactory<Integer> outAreaRowsFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(3, 100, 4);
        outAreaRowsSpinner.setValueFactory(outAreaRowsFactory);

        int outAreaRows = getIntPreference("outArea-visibleLines-num", 4, 3, 100);
        outAreaRowsSpinner.getValueFactory().setValue(outAreaRows);

        // Log Area Rows Spinner (min: 3, max: 100)
        SpinnerValueFactory<Integer> logAreaRowsFactory =
                new SpinnerValueFactory.IntegerSpinnerValueFactory(3, 100, 4);
        logAreaRowsSpinner.setValueFactory(logAreaRowsFactory);

        int logAreaRows = getIntPreference("logArea-visibleLines-num", 4, 3, 100);
        logAreaRowsSpinner.getValueFactory().setValue(logAreaRows);

        // Add input validation for editable spinners
        addSpinnerValidation(cmdColumnsSpinner, 1, 500);
        addSpinnerValidation(outAreaRowsSpinner, 3, 100);
        addSpinnerValidation(logAreaRowsSpinner, 3, 100);
    }

    private int getIntPreference(String key, int defaultValue, int minValue, int maxValue) {
        Object prefValue = preferencesController.getPreference(key);
        int valueToBeLoaded = defaultValue;

        try {
            int parsedValue = Integer.parseInt(prefValue.toString());
            if (parsedValue >= minValue && parsedValue <= maxValue) {
                valueToBeLoaded = parsedValue;
            } else {
                System.err.println("Value for " + key + " out of range. Using default: " + defaultValue);
            }
        } catch (NumberFormatException e) {
            System.err.println("Invalid value for " + key + ". Using default: " + defaultValue);
        }

        return valueToBeLoaded;
    }

    private void addSpinnerValidation(Spinner<Integer> spinner, int minValue, int maxValue) {
        spinner.getEditor().textProperty().addListener((obs, oldValue, newValue) -> {
            if (!newValue.matches("\\d*")) {
                spinner.getEditor().setText(oldValue);
            }
        });

        spinner.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused) {
                String text = spinner.getEditor().getText();
                try {
                    int value = Integer.parseInt(text);
                    if (value < minValue) {
                        spinner.getValueFactory().setValue(minValue);
                    } else if (value > maxValue) {
                        spinner.getValueFactory().setValue(maxValue);
                    } else {
                        spinner.getValueFactory().setValue(value);
                    }
                } catch (NumberFormatException e) {
                    spinner.getValueFactory().setValue(spinner.getValue());
                }
            }
        });
    }

    @FXML
    private void handleSave() {
        String cmdFont = cmdFontCombobox.getValue();
        String outputFont = outputFontCombobox.getValue();
        String logFont = logFontCombobox.getValue();

        int cmdColumns = cmdColumnsSpinner.getValue();
        int outAreaRows = outAreaRowsSpinner.getValue();
        int logAreaRows = logAreaRowsSpinner.getValue();

        if (outAreaRows < 3) {
            showAlert(i18n.get("preferences.error.title"), i18n.get("preferences.error.outAreaRows"));
            return;
        }
        if (logAreaRows < 3) {
            showAlert(i18n.get("preferences.error.title"), i18n.get("preferences.error.logAreaRows"));
            return;
        }

        String selectedLanguageDisplay = languageCombobox.getValue();
        String languageTag = getLanguageTagFromDisplay(selectedLanguageDisplay);
        preferencesController.setPreference("language-tag", languageTag.replace("_", "-"));

        preferencesController.setPreference("cmdLine-font", cmdFont);
        preferencesController.setPreference("outArea-font", outputFont);
        preferencesController.setPreference("logArea-font", logFont);
        preferencesController.setPreference("cmdLine-columns-num", cmdColumns);
        preferencesController.setPreference("outArea-visibleLines-num", outAreaRows);
        preferencesController.setPreference("logArea-visibleLines-num", logAreaRows);

        logService.log(i18n.get("log.preferencesSaved"));
        logService.log(i18n.get("log.restartRequired"));

        Stage stage = (Stage) cmdFontLabel.getScene().getWindow();
        stage.close();
    }

    private String getLanguageTagFromDisplay(String displayName) {
        for (Map.Entry<String, String> entry : availableLanguages.entrySet()) {
            if (entry.getValue().equals(displayName)) {
                return entry.getKey();
            }
        }
        return "en_EN";
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
