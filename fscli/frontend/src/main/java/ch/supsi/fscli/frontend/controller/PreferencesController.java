package ch.supsi.fscli.frontend.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import presentation.PreferencesService;
import presentation.PreferencesServiceImpl;

public class PreferencesController {
    private static PreferencesController myself;

    private final PreferencesService preferencesService;


    protected PreferencesController() {
        this.preferencesService = PreferencesServiceImpl.getInstance();
    }

    public static PreferencesController getInstance() {
        if (myself == null) {
            myself = new PreferencesController();
        }
        return myself;
    }


    public Object getPreference(String key) {
        return preferencesService.getPreference(key);
    }

    public void setPreference(String key, String value) {
        preferencesService.setPreference(key, value);
    }

    public void savePreferences() {
        preferencesService.savePreferences();
    }
}
