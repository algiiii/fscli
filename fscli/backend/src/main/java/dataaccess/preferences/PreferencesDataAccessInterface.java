package dataaccess.preferences;

import com.google.inject.ImplementedBy;

import java.nio.file.Path;
import java.util.Properties;

@ImplementedBy(PreferencesPropertiesDataAccess.class)
public interface PreferencesDataAccessInterface {

    Properties getPreferences();

    void setPreference(String key, String string);

    Path getUserPreferencesDirectoryPath();

    Object getUserPreference(String key);

}
