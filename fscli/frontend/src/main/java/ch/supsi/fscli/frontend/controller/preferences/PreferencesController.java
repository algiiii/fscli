package ch.supsi.fscli.frontend.controller.preferences;

import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;


public class PreferencesController implements IPreferencesController {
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


    @Override
    public Object getPreference(String key) {
        return model.getPreference(key);
    }

    @Override
    public void setPreference(String key, Object value) {

        model.setPreference(key, value);

    }


}
