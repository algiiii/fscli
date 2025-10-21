package dataaccess;

import com.sun.source.doctree.SystemPropertyTree;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {
    private static final String userHomeDirectory = System.getProperty("user.home");
    private static final String preferencesDirectory = ".customFileSystem";
    private static final String preferencesFile = "preferences.properties";


    public static PreferencesPropertiesDataAccess mySelf;
    private static Properties userPreferences;

    //Protected default constructor to avoid new instace being requested from clients
    private PreferencesPropertiesDataAccess() {
    }

    public static PreferencesPropertiesDataAccess getInstance() {
        if (mySelf == null)
            mySelf = new PreferencesPropertiesDataAccess();
        return mySelf;
    }

    //return true if exist preferences directory
    private boolean userPreferencesDirectoryExists() {
        return Files.exists(this.getUserPreferencesDirectoryPath());
    }

    //return true if exist a preferences file
    private boolean userPreferencesFileExists() {
        return Files.exists(this.getUserPreferencesFilePath());
    }

    private Path getUserPreferencesFilePath() {
        return Path.of(userHomeDirectory, preferencesDirectory, preferencesFile);
    }

    //this funcion create the directory for the preferences if dosen't exist
    private Path createUserPreferencesDirectory() {
        try {
            return Files.createDirectories(this.getUserPreferencesDirectoryPath());
        } catch (IOException e) {
            System.err.println("Errore nella creazione della directory delle preferenze: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    //this function is used to load the preferences from  the preferences file
    private Properties loadPreferences(Path path) {
        Properties preferences = new Properties();
        try {
            try (FileInputStream fileInputStream = new FileInputStream(path.toFile())) {
                preferences.load(fileInputStream);

            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return preferences;
    }

    //this function create a UserPreferences file with the default preferences
    private boolean createUserPreferencesFile(Properties defaultPreferences) {
        if (defaultPreferences == null)
            return false;
        if (!userPreferencesDirectoryExists()) {
            if (this.createUserPreferencesDirectory() == null)
                return false;
        }
        if (!userPreferencesFileExists()) {

            try {
                // create user preferences file (with default preferences)
                try (FileOutputStream outputStream = new FileOutputStream(this.getUserPreferencesFilePath().toFile())) {
                    defaultPreferences.store(outputStream, "User Preferences");
                }
                return true;
            } catch (IOException e) {
                System.err.println("Errore nella creazione del file delle preferenze: " + e.getMessage());
                return false;
            }
        }
        return true;

    }

    private void savePreferences() {
        if (userPreferences == null) {
            return;
        }

        try (FileOutputStream fileOutputStream = new FileOutputStream(getUserPreferencesFilePath().toFile())) {
            userPreferences.store(fileOutputStream, "User Preferences");
            System.out.println("Preferences saved successfully");
        } catch (IOException e) {
            System.err.println("Failed to save preferences: " + e.getMessage());
            e.printStackTrace();
        }
    }


    //is a function to give the User preferences and to read them from the correct directory and file.
    @Override
    public Properties getPreferences() {
        if (userPreferences != null) {
            return userPreferences;
        }
        //prova a caricare le preferenze utente dal file
        userPreferences = this.loadPreferences(this.getUserPreferencesDirectoryPath());


        if (!this.createUserPreferencesFile(this.loadDefaultPreferences()))
            System.out.println("Impossibile caricare le preferenze utente, verranno caricate quelle di defualt");

        userPreferences = loadDefaultPreferences();

        return userPreferences;
    }

    private Properties loadDefaultPreferences() {
        Properties defaultPreferences = new Properties();
        defaultPreferences.setProperty("language-tag", "it-IT");
        defaultPreferences.setProperty("cmdLine-colums-num", "3");
        //must be>=3
        defaultPreferences.setProperty("outArea-visibleLines-num", "4");
        //must be>=3
        defaultPreferences.setProperty("logArea-visibleLines-num", "4");
        defaultPreferences.setProperty("cmdLine-font", "Arial");
        defaultPreferences.setProperty("outArea-font", "Arial");
        defaultPreferences.setProperty("logArea-font", "Arial");
        return defaultPreferences;
    }

    @Override
    public void setPreference(String key, String string) {
        getPreferences().setProperty(key, string);
        savePreferences();
    }


    @Override
    public Path getUserPreferencesDirectoryPath() {
        return Path.of(userHomeDirectory, preferencesDirectory);
    }

    @Override
    public Object getUserPreference(String key) {
        if (key == null || key.isEmpty())
            return null;
        return userPreferences.get(key);
    }

}
