package dataaccess;

import dataaccess.preferences.PreferencesPropertiesDataAccess;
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
        dao = new PreferencesPropertiesDataAccess();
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
        assertNotNull(tmp1.getProperty("language-tag"));
    }

    @Test
    void setPreferencesTest() {
        dao.setPreference("logArea-font", "font1");
        assertEquals("font1", dao.getUserPreference("logArea-font"));
    }

}
