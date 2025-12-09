package ch.supsi.fscli.frontend.model.preferences;

import application.preferences.PreferencesApplication;
import application.preferences.PreferencesApplicationInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.nio.file.Path;

@Singleton
public class PreferencesModel implements IPreferencesModel {
    private static PreferencesModel mySelf;
    private final PreferencesApplicationInterface preferences;

    @Inject
    public PreferencesModel(PreferencesApplicationInterface preferences) {
        this.preferences = preferences;
    }

    @Override
    public void setPreference(String value, Object obj) {
        preferences.setPreference(value, obj);
    }

    @Override
    public Object getPreference(String key) {
        return preferences.getPreference(key);
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return preferences.getUserPreferencesDirectoryPath();
    }
}
