package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

@Singleton
public class PreferencesViewFxml {

    @FXML
    private Label cmdFontLabel;
    @FXML
    private Label cmdColumnsLabel;
    @FXML
    private Label outputFontLabel;
    @FXML
    private Label outAreaRowsLabel;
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

    private final IPreferencesController preferencesController;

    @Inject
    public PreferencesViewFxml(IPreferencesController preferencesController) {
        this.preferencesController = preferencesController;
    }

    @FXML
    public void initialize() {


        cmdFontLabel.setText("Select desired font for Command Line: ");
        outputFontLabel.setText("Select desired font for Output Area: ");
        logFontLabel.setText("Select desired font for Log Area: ");

        // Populate font comboboxes with available fonts
        cmdFontCombobox.getItems().addAll(Font.getFamilies());
        outputFontCombobox.getItems().addAll(Font.getFamilies());
        logFontCombobox.getItems().addAll(Font.getFamilies());

        // Load saved font values
        cmdFontCombobox.setValue(preferencesController.getPreference("cmdLine-font").toString());
        outputFontCombobox.setValue(preferencesController.getPreference("outArea-font").toString());
        logFontCombobox.setValue(preferencesController.getPreference("logArea-font").toString());

        // Initialize spinners with SpinnerValueFactory
        initializeSpinners();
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
        // Get font values
        String cmdFont = cmdFontCombobox.getValue();
        String outputFont = outputFontCombobox.getValue();
        String logFont = logFontCombobox.getValue();

        // Get numeric values from spinners
        int cmdColumns = cmdColumnsSpinner.getValue();
        int outAreaRows = outAreaRowsSpinner.getValue();
        int logAreaRows = logAreaRowsSpinner.getValue();

        // Validate minimum constraints
        if (outAreaRows < 3) {
            showAlert("Invalid Value", "Output Area rows must be at least 3");
            return;
        }
        if (logAreaRows < 3) {
            showAlert("Invalid Value", "Log Area rows must be at least 3");
            return;
        }

        // Save all preferences
        preferencesController.setPreference("cmdLine-font", cmdFont);
        preferencesController.setPreference("outArea-font", outputFont);
        preferencesController.setPreference("logArea-font", logFont);
        preferencesController.setPreference("cmdLine-columns-num", cmdColumns);
        preferencesController.setPreference("outArea-visibleLines-num", outAreaRows);
        preferencesController.setPreference("logArea-visibleLines-num", logAreaRows);

        System.out.println("Preferences saved successfully");

        // Close preferences window on save
        Stage stage = (Stage) cmdFontLabel.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
