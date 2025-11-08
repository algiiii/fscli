package business.preferences;

import java.nio.file.Path;

public interface PreferencesBusinessInterface {

    Object getPreferences(String key);

    void setPreferences(String key, Object value);

    Path getUserPreferencesDirectoryPath();
}
