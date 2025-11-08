package dataaccess.preferences;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

//TODO verificare l'uso corretto delle varie funzioni, ci sono molte funzioni che fanno la stessa cose e sono gestite in modo errato, implementare il test per verificare  che sono errate e correggerle
public class PreferencesPropertiesDataAccess implements PreferencesDataAccessInterface {
    private static final String USER_HOME = System.getProperty("user.home");
    private static final String PREF_DIR_NAME = ".customFileSystem";
    private static final String PREF_FILE_NAME = "preferences.properties";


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

    //PATH_UTILITIES

    //returns the path of the file
    private Path getUserPreferencesFilePath() {
        return Path.of(USER_HOME, PREF_DIR_NAME, PREF_FILE_NAME);
    }


    //return true if exist preferences directory
    private boolean userPreferencesDirectoryExists() {
        //returns true if the directory doesn't exist
        return Files.isDirectory(this.getUserPreferencesDirectoryPath());
    }

    //return true if exist a preferences file
    private boolean userPreferencesFileExists() {
        //returns true if the file exist
        return Files.isRegularFile(this.getUserPreferencesFilePath());
    }

    //CREATION
    private Properties loadPreferences() {
        Properties preferences = new Properties();
        if (!userPreferencesFileExists()) {

            createUserPreferencesFile();
        }

        //Dopo aver creato la directory e il file con quelle di default provo le leggo, se invece esiste la directory leggo direttamente e returno.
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
            if (this.createUserPreferencesDirectory() == null) //perchè la funzione restituisce il path quando crea la cartellas
                System.out.println("impossibile creare la directory");
        }
        userPreferences = this.loadDefaultPreferences();

        try {
            // create user preferences file (with default preferences)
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
        //must be>=3
        defaultPreferences.setProperty("outArea-visibleLines-num", "4");
        //must be>=3
        defaultPreferences.setProperty("logArea-visibleLines-num", "4");
        defaultPreferences.setProperty("cmdLine-font", "Arial");
        defaultPreferences.setProperty("outArea-font", "Arial");
        defaultPreferences.setProperty("logArea-font", "Arial");
        return defaultPreferences;
    }


    private void savePreferences() {
        //quando voglio salvare,quindi settare delle preferenze che però non ho ancora creato il file,
        if (!userPreferencesFileExists()) {
            createUserPreferencesFile();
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
    //OVERRIDE METHODS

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

    //returns the preferencesDirectoryPath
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
