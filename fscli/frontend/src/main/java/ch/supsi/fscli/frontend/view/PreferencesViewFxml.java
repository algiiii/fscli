package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.rmi.ServerError;
import java.util.Arrays;
import java.util.List;

public class PreferencesViewFxml {

    @FXML
    private Label cmdFontLabel;
    @FXML
    private Label outputFontLabel;

    @FXML
    private Label logFontLabel;

    @FXML
    private ComboBox<String> cmdFontCombobox;

    @FXML
    private ComboBox<String> outputFontCombobox;

    @FXML
    private ComboBox<String> logFontCombobox;

    @FXML
    private Button saveButton;

    private PreferencesController preferencesController;

    @FXML
    public void initialize() {
        //TODO implementare comportamento iniziale della finestra (valori di default...)
        this.preferencesController = PreferencesController.getInstance();

        cmdFontSlider.setValue(checkPreferencesSliderValues("cmd-font"));
        outputFontSlider.setValue(checkPreferencesSliderValues("output-font"));
        logFontSlider.setValue(checkPreferencesSliderValues("log-font"));

        //TODO aggiungere altri valori come numeri colonne e altro
    }

    private int checkPreferencesSliderValues(String key) {
        Object cmdFontValue = preferencesController.getPreference(key);
        //Default value
        int valueToBeLoaded = 10;
        try {
            int parsedValue = Integer.parseInt(cmdFontValue.toString());
            if (parsedValue >= 1 && parsedValue <= 99) {
                valueToBeLoaded = parsedValue;
            }
        } catch (IllegalArgumentException e) {
            System.err.println("Value stored in the preferences file NOT VALID!");
        }
        return valueToBeLoaded;
    }

    @FXML
    private void handleSave() {
        //TODO gestire salvataggio
        //check every available preference and override them

        //TODO
        String cmdFont = cmdFontCombobox.getValue();
        String outputFont = cmdFontCombobox.getValue();
        String logFont = cmdFontCombobox.getValue();

        //TODO missing some preferences

        //saving in the file
        preferencesController.setPreference("cmd-font", cmdFont);
        preferencesController.setPreference("output-font", outputFont);
        preferencesController.setPreference("log-font", logFont);
    }

}
