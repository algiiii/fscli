package ch.supsi.fscli.frontend.controller;

import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;


public class PreferencesController {
    private static PreferencesController myself;

    IPreferencesModel model;


    protected PreferencesController() {

    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
            myself.initialize();
        }
        return myself;
    }

    public void initialize() {
        model = PreferencesModel.getInstance();
    }


    public Object getPreference(String key) {
        return model.getPreferences(key);
    }

    public void setPreference(String key, Object value) {

        model.setPreferences(key, value);

    }


}
