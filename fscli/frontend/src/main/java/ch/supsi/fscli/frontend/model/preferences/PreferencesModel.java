package ch.supsi.fscli.frontend.model.preferences;

import java.nio.file.Path;
import java.util.prefs.Preferences;

public class PreferencesModel implements IPreferencesModel {
    private static PreferencesModel mySelf;

    @Override
    public void setPreferences(String value, Object obj) {

    }

    @Override
    public Object getPreferences(String key) {
        return null;
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return null;
    }
}
