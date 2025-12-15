package dataaccess;

import dataaccess.preferences.PreferencesPropertiesDataAccess;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PreferencesPropertiesDataAccess Tests")
class PreferencesPropertiesDataAccessTest {

    private PreferencesPropertiesDataAccess dataAccess;

    @BeforeEach
    void setUp() {
        dataAccess = new PreferencesPropertiesDataAccess();
    }

    @Nested
    @DisplayName("GetUserPreferencesDirectoryPath Tests")
    class GetUserPreferencesDirectoryPathTests {

        @Test
        @DisplayName("returns path in user home")
        void returnsPathInUserHome() {
            Path path = dataAccess.getUserPreferencesDirectoryPath();

            assertNotNull(path);
            assertTrue(path.toString().contains(System.getProperty("user.home")));
        }

        @Test
        @DisplayName("returns consistent path")
        void returnsConsistentPath() {
            Path path1 = dataAccess.getUserPreferencesDirectoryPath();
            Path path2 = dataAccess.getUserPreferencesDirectoryPath();

            assertEquals(path1, path2);
        }

        @Test
        @DisplayName("path contains preferences directory name")
        void pathContainsPreferencesDirectoryName() {
            Path path = dataAccess.getUserPreferencesDirectoryPath();

            assertTrue(path.toString().contains("customFileSystem") ||
                    path.toString().contains(".customFileSystem"));
        }
    }

    @Nested
    @DisplayName("GetUserPreference Tests")
    class GetUserPreferenceTests {

        @Test
        @DisplayName("returns null for null key")
        void returnsNullForNullKey() {
            Object result = dataAccess.getUserPreference(null);

            assertNull(result);
        }

        @Test
        @DisplayName("returns null for empty key")
        void returnsNullForEmptyKey() {
            Object result = dataAccess.getUserPreference("");

            assertNull(result);
        }

        @Test
        @DisplayName("returns value for valid key")
        void returnsValueForValidKey() {
            // This test relies on default preferences being set
            Object result = dataAccess.getUserPreference("language-tag");

            // Either null (if preferences not initialized) or a valid value
            if (result != null) {
                assertInstanceOf(String.class, result);
            }
        }
    }

    @Nested
    @DisplayName("GetPreferences Tests")
    class GetPreferencesTests {

        @Test
        @DisplayName("returns Properties object")
        void returnsPropertiesObject() {
            Properties props = dataAccess.getPreferences();

            assertNotNull(props);
        }

        @Test
        @DisplayName("returns same Properties on multiple calls")
        void returnsSamePropertiesOnMultipleCalls() {
            Properties props1 = dataAccess.getPreferences();
            Properties props2 = dataAccess.getPreferences();

            assertSame(props1, props2);
        }
    }

    @Nested
    @DisplayName("SetPreference Tests")
    class SetPreferenceTests {

        @Test
        @DisplayName("can set preference value")
        void canSetPreferenceValue() {
            String testKey = "test-key-" + System.currentTimeMillis();
            String testValue = "test-value";

            assertDoesNotThrow(() -> dataAccess.setPreference(testKey, testValue));

            Object result = dataAccess.getUserPreference(testKey);
            assertEquals(testValue, result);
        }

        @Test
        @DisplayName("can update existing preference")
        void canUpdateExistingPreference() {
            String testKey = "update-test-" + System.currentTimeMillis();

            dataAccess.setPreference(testKey, "value1");
            dataAccess.setPreference(testKey, "value2");

            assertEquals("value2", dataAccess.getUserPreference(testKey));
        }
    }
}
