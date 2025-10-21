package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.PreferencesController;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;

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

    private PreferencesModel preferencesModel;

    @FXML
    public void initialize() {
        //TODO implementare comportamento iniziale della finestra (valori di default...)
        cmdFontSlider.setValue(69);
        outputFontSlider.setValue(20);
        logFontSlider.setValue(40);
    }

    @FXML
    private void handleSave() {
        //TODO gestire salvataggio
    }

}
