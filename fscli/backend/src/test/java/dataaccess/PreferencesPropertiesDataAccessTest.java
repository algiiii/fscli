package dataaccess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.Properties;

public class PreferencesPropertiesDataAccessTest {
    private Path tempFile;
    private PreferencesPropertiesDataAccess dao;

    @BeforeEach
    void setUp() {
        dao = PreferencesPropertiesDataAccess.getInstance();
    }

    @Test
    void getUserPreferencesDirectoryPathTest() {
        final String userHomeDirectory = System.getProperty("user.home");
        final String preferencesDirectory = ".customFileSystem";
        Path functionTmp = dao.getUserPreferencesDirectoryPath();
        Path myTmp = Path.of(userHomeDirectory, preferencesDirectory);
        assertEquals(myTmp.toString(), functionTmp.toString());

    }

    @Test
    void testSaveAndLoadDefaultPreferences() {

        Properties tmp1;
        tmp1 = dao.getPreferences();
        assertEquals("ch-CH", tmp1.getProperty("language-tag"));
    }

    //TODO capire cosa fare con i test, se i metodi li lascio package private  quindi posso testarli o se li testo attraverso l'utilizzo degli altri metodi
    @Test
    void setPreferencesTest() {
        dao.setPreference("language-tag", "ch-CH");
        dao.setPreference("logArea-font", "font1");
        assertEquals("ch-CH", dao.getUserPreference("language-tag"));
        assertEquals("font1", dao.getUserPreference("logArea-font"));
    }
}
