package presentation;

public interface PreferencesService {
    Object getPreference(String key);

    void setPreference(String key, Object value);

    void savePreferences();
}
