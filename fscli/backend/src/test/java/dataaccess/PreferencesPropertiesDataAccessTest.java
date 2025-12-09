package dataaccess;

import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Inject;
import dataaccess.preferences.PreferencesPropertiesDataAccess;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.util.Properties;

@ExtendWith(MockitoExtension.class)
public class PreferencesPropertiesDataAccessTest {
    private Path tempFile;

    @Inject
    PreferencesPropertiesDataAccess dao;

    @BeforeEach
    void setUp() {
        Guice.createInjector(new FSModule()).injectMembers(this);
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
        assertEquals("it-IT", tmp1.getProperty("language-tag"));
    }

    //TODO capire cosa fare con i test, se i metodi li lascio package private  quindi posso testarli o se li testo attraverso l'utilizzo degli altri metodi
    @Test
    void setPreferencesTest() {
        dao.setPreference("logArea-font", "font1");
        assertEquals("font1", dao.getUserPreference("logArea-font"));
    }

}
