package business.preferences;

import dataaccess.preferences.PreferencesDataAccessInterface;
import dataaccess.preferences.PreferencesPropertiesDataAccess;

import java.nio.file.Path;


public class PreferencesBusiness implements PreferencesBusinessInterface {
    private static PreferencesBusiness mySelf;

    private PreferencesDataAccessInterface preferencesDao;

    protected PreferencesBusiness() {

    }

    //ho tolto il DAO e l'ho fatto creare in modo statico, cosi non devo passare argomenti
    public static PreferencesBusiness getInstance() {
        if (mySelf == null) {
            mySelf = new PreferencesBusiness();
            mySelf.initialize();
        }
        return mySelf;
    }

    private void initialize() {
        this.preferencesDao = PreferencesPropertiesDataAccess.getInstance();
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
