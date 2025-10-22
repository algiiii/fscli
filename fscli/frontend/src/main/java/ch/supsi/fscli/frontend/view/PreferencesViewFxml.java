package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.rmi.ServerError;

public class PreferencesViewFxml {

    @FXML
    private Label cmdFontLabel;
    @FXML
    private Label outputFontLabel;

    @FXML
    private Label logFontLabel;

    @FXML
    private Slider cmdFontSlider;

    @FXML
    private Slider outputFontSlider;

    @FXML
    private Slider logFontSlider;

    @FXML
    private Button saveButton;

    private PreferencesController preferencesController;

    @FXML
    public void initialize() {
        //TODO implementare comportamento iniziale della finestra (valori di default...)
        this.preferencesController = PreferencesController.getInstance();

        cmdFontSlider.setValue(checkPreferencesSliderValues("cmdFont"));
        outputFontSlider.setValue(checkPreferencesSliderValues("outputFont"));
        logFontSlider.setValue(checkPreferencesSliderValues("logFont"));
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

    }

}
