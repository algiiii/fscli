package dataaccess.preferences;

import com.google.inject.Singleton;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

@Singleton
public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {
    private static final String USER_HOME = System.getProperty("user.home");
    private static final String PREF_DIR_NAME = ".customFileSystem";
    private static final String PREF_FILE_NAME = "preferences.properties";

    private Properties userPreferences;

    public PreferencesPropertiesDataAccess() {
    }

    private Path getUserPreferencesFilePath() {
        return Path.of(USER_HOME, PREF_DIR_NAME, PREF_FILE_NAME);
    }

    private boolean userPreferencesDirectoryExists() {
        return Files.isDirectory(this.getUserPreferencesDirectoryPath());
    }

    private boolean userPreferencesFileExists() {
        return Files.isRegularFile(this.getUserPreferencesFilePath());
    }

    private Properties loadPreferences() {
        Properties preferences = new Properties();
        if (!userPreferencesFileExists()) {
            createUserPreferencesFile();
        }

        try {
            try (FileInputStream fileInputStream = new FileInputStream(getUserPreferencesFilePath().toFile())) {
                preferences.load(fileInputStream);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return preferences;
    }

    private void createUserPreferencesFile() {
        if (!userPreferencesDirectoryExists()) {
            if (this.createUserPreferencesDirectory() == null)
                System.out.println("impossibile creare la directory");
        }
        userPreferences = this.loadDefaultPreferences();

        try {
            try (FileOutputStream outputStream = new FileOutputStream(this.getUserPreferencesFilePath().toFile())) {
                userPreferences.store(outputStream, "User Preferences");
            }
        } catch (IOException e) {
            System.err.println("Errore nella creazione del file delle preferenze: " + e.getMessage());
        }
    }

    private Path createUserPreferencesDirectory() {
        try {
            return Files.createDirectories(this.getUserPreferencesDirectoryPath());
        } catch (IOException e) {
            System.err.println("Errore nella creazione della directory delle preferenze: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        defaultPreferences.setProperty("language-tag", "it-IT");
        defaultPreferences.setProperty("cmdLine-columns-num", "80");
        defaultPreferences.setProperty("outArea-visibleLines-num", "4");
        defaultPreferences.setProperty("logArea-visibleLines-num", "4");
        defaultPreferences.setProperty("cmdLine-font", "Arial");
        defaultPreferences.setProperty("outArea-font", "Arial");
        defaultPreferences.setProperty("logArea-font", "Arial");
        return defaultPreferences;
    }

    private void savePreferences() {
        if (!userPreferencesFileExists()) {
            createUserPreferencesFile();
            return;
        }
        try (FileOutputStream fileOutputStream = new FileOutputStream(getUserPreferencesFilePath().toFile())) {
            userPreferences.store(fileOutputStream, "User Preferences");
        } catch (IOException e) {
            System.err.println("Failed to save preferences: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public Properties getPreferences() {
        if (userPreferences != null)
            return userPreferences;
        else
            userPreferences = loadPreferences();

        return userPreferences;
    }

    @Override
    public void setPreference(String key, String string) {
        if (userPreferences == null)
            userPreferences = loadPreferences();
        userPreferences.setProperty(key, string);
        savePreferences();
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return Path.of(USER_HOME, PREF_DIR_NAME);
    }

    @Override
    public Object getUserPreference(String key) {
        if (key == null || key.isEmpty())
            return null;
        if (userPreferences == null)
            userPreferences = getPreferences();
        return userPreferences.get(key);
    }
}
