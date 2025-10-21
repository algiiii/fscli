package ch.supsi.fscli.frontend.model.preferences;

import application.preferences.PreferencesApplication;
import application.preferences.PreferencesApplicationInterface;

import java.nio.file.Path;

public class PreferencesModel implements IPreferencesModel {
    private static PreferencesModel mySelf;
    //connect the frontEnd with backEnd
    private PreferencesApplicationInterface preferences;

    public static PreferencesModel getInstance() {
        if (mySelf == null) {
            mySelf = new PreferencesModel();
            mySelf.initialize();
        }
        return mySelf;
    }

    public void initialize() {
        preferences = PreferencesApplication.getInstance();
    }

    @Override
    public void setPreferences(String value, Object obj) {
        preferences.setPreference(value, obj);
    }

    @Override
    public Object getPreferences(String key) {
        return preferences.getPreference(key);
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return preferences.getUserPreferencesDirectoryPath();
    }
}
