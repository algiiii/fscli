package business.preferences;

import dataaccess.preferences.PreferencesDataAccessInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.nio.file.Path;

@Singleton
public class PreferencesBusiness implements PreferencesBusinessInterface {

    private final PreferencesDataAccessInterface preferencesDao;

    @Inject
    public PreferencesBusiness(PreferencesDataAccessInterface preferencesDao) {
        this.preferencesDao = preferencesDao;
    }

    @Override
    public Object getPreferences(String key) {
        return preferencesDao.getUserPreference(key);
    }

    @Override
    public void setPreferences(String key, Object value) {
        this.preferencesDao.setPreference(key, value.toString());
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return preferencesDao.getUserPreferencesDirectoryPath();
    }
}
