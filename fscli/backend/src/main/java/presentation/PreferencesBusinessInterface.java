package presentation;

public interface PreferencesBusinessInterface {
    //String getCurrentLanguage();

    Object getPreference(String key);

    void setPreference(String key, Object value);

    void savePreferences();
}
