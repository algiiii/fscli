package business.preferences;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import dataaccess.preferences.PreferencesDataAccessInterface;
import dataaccess.preferences.PreferencesPropertiesDataAccess;

import java.nio.file.Path;

@Singleton
public class PreferencesBusiness implements PreferencesBusinessInterface {
    private static PreferencesBusiness mySelf;

    private final PreferencesDataAccessInterface preferencesDao;

    @Inject
    private PreferencesBusiness(PreferencesDataAccessInterface preferencesDao) {
        this.preferencesDao = preferencesDao;
    }

    @Override
    public Object getPreferences(String key) {


        return preferencesDao.getUserPreference(key);
    }
    //in this code when i set a preference, i save the preferences

    @Override
    public void setPreferences(String key, Object value) {
        this.preferencesDao.setPreference(key, value.toString());
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return preferencesDao.getUserPreferencesDirectoryPath();
    }
}
