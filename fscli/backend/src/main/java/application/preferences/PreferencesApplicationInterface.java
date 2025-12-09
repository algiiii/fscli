package application.preferences;

import com.google.inject.ImplementedBy;

import java.nio.file.Path;

@ImplementedBy(PreferencesApplication.class)
public interface PreferencesApplicationInterface {
    Object getPreference(String key);

    void setPreference(String key, Object value);

    Path getUserPreferencesDirectoryPath();

}
