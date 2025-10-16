package business;

import presentation.PreferencesBusinessInterface;

import java.util.Properties;

public class PreferencesModel implements PreferencesBusinessInterface {
    private static PreferencesModel instance;


    protected PreferencesModel() {
        //TODO DA RIEMPIRE CON preferencesDao e userPreferences
    }

    public static PreferencesModel getInstance() {
        if (instance == null) {
            instance = new PreferencesModel();
        }
        return instance;
    }

    public void setPreference(String key, Object value) {
        if (key != null && !key.isEmpty() && value != null) {
            //TODO meccanismo chiave valore delle preferenze per i json
            //userPreferences.setProperty(key, String.valueOf(value));
        } else {
            System.err.println("PreferencesModel: Invalid key or value for setPreference. Key: " + key);
        }
    }

    public void savePreferences() {
        try {
            //TODO
            //preferencesDao.savePreferences(this.userPreferences);   // Delega il salvataggio al DAO
            System.out.println("Preferences saved successfully.");
        } catch (IllegalArgumentException e) {
            System.err.println("PreferencesModel: Error saving preferences: " + e.getMessage());
        }
    }

    @Override
    public Object getPreference(String key) {
        if (key == null || key.isEmpty()) {
            return null;
        }
        //return userPreferences.get(key);
        return null;
    }
}
