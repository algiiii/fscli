package business.preferences;

import com.google.inject.ImplementedBy;

import java.nio.file.Path;

@ImplementedBy(PreferencesBusiness.class)
public interface PreferencesBusinessInterface {

    Object getPreferences(String key);

    void setPreferences(String key, Object value);

    Path getUserPreferencesDirectoryPath();
}
