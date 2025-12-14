package business;

import business.preferences.PreferencesBusiness;
import dataaccess.preferences.PreferencesDataAccessInterface;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PreferencesBusiness Tests")
class PreferencesBusinessTest {

    @Mock
    private PreferencesDataAccessInterface preferencesDao;

    @InjectMocks
    private PreferencesBusiness preferencesBusiness;

    @Nested
    @DisplayName("Get Preferences Tests")
    class GetPreferencesTests {

        @Test
        @DisplayName("getPreferences returns value from DAO")
        void getPreferences_returnsValueFromDAO() {
            String key = "language-tag";
            String expectedValue = "it-IT";
            when(preferencesDao.getUserPreference(key)).thenReturn(expectedValue);

            Object result = preferencesBusiness.getPreferences(key);

            assertEquals(expectedValue, result);
            verify(preferencesDao).getUserPreference(key);
        }

        @Test
        @DisplayName("getPreferences returns null for missing key")
        void getPreferences_returnsNullForMissingKey() {
            String key = "nonexistent-key";
            when(preferencesDao.getUserPreference(key)).thenReturn(null);

            Object result = preferencesBusiness.getPreferences(key);

            assertNull(result);
        }

        @Test
        @DisplayName("getPreferences returns integer value")
        void getPreferences_returnsIntegerValue() {
            String key = "cmdLine-columns-num";
            String expectedValue = "80";
            when(preferencesDao.getUserPreference(key)).thenReturn(expectedValue);

            Object result = preferencesBusiness.getPreferences(key);

            assertEquals("80", result);
        }

        @Test
        @DisplayName("getPreferences retrieves different preference types")
        void getPreferences_retrievesDifferentTypes() {
            when(preferencesDao.getUserPreference("language-tag")).thenReturn("en-EN");
            when(preferencesDao.getUserPreference("cmdLine-font")).thenReturn("Arial");
            when(preferencesDao.getUserPreference("outArea-visibleLines-num")).thenReturn("5");

            assertEquals("en-EN", preferencesBusiness.getPreferences("language-tag"));
            assertEquals("Arial", preferencesBusiness.getPreferences("cmdLine-font"));
            assertEquals("5", preferencesBusiness.getPreferences("outArea-visibleLines-num"));
        }
    }

    @Nested
    @DisplayName("Set Preferences Tests")
    class SetPreferencesTests {

        @Test
        @DisplayName("setPreferences delegates to DAO")
        void setPreferences_delegatesToDAO() {
            String key = "logArea-font";
            String value = "Consolas";

            preferencesBusiness.setPreferences(key, value);

            verify(preferencesDao).setPreference(key, value);
        }

        @Test
        @DisplayName("setPreferences converts object to string")
        void setPreferences_convertsObjectToString() {
            String key = "cmdLine-columns-num";
            Integer value = 100;

            preferencesBusiness.setPreferences(key, value);

            verify(preferencesDao).setPreference(key, "100");
        }

        @Test
        @DisplayName("setPreferences handles boolean value")
        void setPreferences_handlesBooleanValue() {
            String key = "some-boolean-pref";
            Boolean value = true;

            preferencesBusiness.setPreferences(key, value);

            verify(preferencesDao).setPreference(key, "true");
        }

        @Test
        @DisplayName("setPreferences updates existing preference")
        void setPreferences_updatesExistingPreference() {
            String key = "language-tag";

            preferencesBusiness.setPreferences(key, "it-IT");
            preferencesBusiness.setPreferences(key, "en-EN");

            verify(preferencesDao, times(2)).setPreference(eq(key), anyString());
        }
    }

    @Nested
    @DisplayName("Directory Path Tests")
    class DirectoryPathTests {

        @Test
        @DisplayName("getUserPreferencesDirectoryPath returns path from DAO")
        void getUserPreferencesDirectoryPath_returnsPathFromDAO() {
            Path expectedPath = Path.of(System.getProperty("user.home"), ".customFileSystem");
            when(preferencesDao.getUserPreferencesDirectoryPath()).thenReturn(expectedPath);

            Path result = preferencesBusiness.getUserPreferencesDirectoryPath();

            assertEquals(expectedPath, result);
            verify(preferencesDao).getUserPreferencesDirectoryPath();
        }

        @Test
        @DisplayName("getUserPreferencesDirectoryPath returns correct structure")
        void getUserPreferencesDirectoryPath_returnsCorrectStructure() {
            Path mockPath = Path.of("/home/testuser", ".customFileSystem");
            when(preferencesDao.getUserPreferencesDirectoryPath()).thenReturn(mockPath);

            Path result = preferencesBusiness.getUserPreferencesDirectoryPath();

            assertTrue(result.toString().contains(".customFileSystem"));
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("getPreferences with empty key")
        void getPreferences_withEmptyKey() {
            when(preferencesDao.getUserPreference("")).thenReturn(null);

            Object result = preferencesBusiness.getPreferences("");

            assertNull(result);
        }

        @Test
        @DisplayName("setPreferences with empty value")
        void setPreferences_withEmptyValue() {
            String key = "empty-pref";
            String value = "";

            preferencesBusiness.setPreferences(key, value);

            verify(preferencesDao).setPreference(key, "");
        }

        @Test
        @DisplayName("getPreferences called multiple times returns same value")
        void getPreferences_calledMultipleTimes() {
            String key = "test-key";
            when(preferencesDao.getUserPreference(key)).thenReturn("test-value");

            assertEquals("test-value", preferencesBusiness.getPreferences(key));
            assertEquals("test-value", preferencesBusiness.getPreferences(key));
            assertEquals("test-value", preferencesBusiness.getPreferences(key));

            verify(preferencesDao, times(3)).getUserPreference(key);
        }
    }
}
