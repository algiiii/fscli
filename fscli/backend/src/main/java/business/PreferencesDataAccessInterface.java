package business;

import java.util.Properties;

public interface PreferencesDataAccessInterface {

    Properties getPreferences();

    void savePreferences(Properties properties);
}
