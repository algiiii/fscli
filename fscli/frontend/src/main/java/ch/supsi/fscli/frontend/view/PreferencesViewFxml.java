package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.PreferencesController;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import presentation.PreferencesService;
import presentation.PreferencesServiceImpl;

public class PreferencesViewFxml {
    @FXML
    private Label label;

    @FXML
    private Button saveButton;

    @FXML
    private Slider fontOutputSlider;

    private PreferencesController preferencesController;

    @FXML
    public void initialize() {
        //TODO implementare comportamento iniziale della finestra (valori di default...)
        fontOutputSlider.setValue(20);
    }

    @FXML
    private void handleSave() {
        //TODO gestire salvataggio
    }

}
