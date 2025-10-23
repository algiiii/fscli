package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Font;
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

        cmdFontLabel.setText("Select desired font for Command Line: ");
        outputFontLabel.setText("Select desired font for Output Area: ");
        logFontLabel.setText("Select desired font for Log Area: ");

        //TODO use avaiable fonts --> per ora hard coded, quando serve una feature apposta visto che java supporta Fonts
        cmdFontCombobox.getItems().addAll(Font.getFontNames());
        outputFontCombobox.getItems().addAll(Font.getFontNames());
        logFontCombobox.getItems().addAll(Font.getFontNames());

        // Precompila i valori salvati nel ComboBox per la lingua
        cmdFontCombobox.setValue(preferencesController.getPreference("cmdLine-font").toString());
        outputFontCombobox.setValue(preferencesController.getPreference("outArea-font").toString());
        logFontCombobox.setValue(preferencesController.getPreference("logArea-font").toString());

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
        String outputFont = outputFontCombobox.getValue();
        String logFont = logFontCombobox.getValue();

        //TODO missing some preferences

        //saving in the file
        preferencesController.setPreference("cmdLine-font", cmdFont);
        preferencesController.setPreference("outArea-font", outputFont);
        preferencesController.setPreference("logArea-font", logFont);


        // Close preferences window on save
        Stage stage = (Stage) cmdFontLabel.getScene().getWindow();
        stage.close();
    }

}
