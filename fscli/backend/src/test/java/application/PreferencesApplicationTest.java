package application;

import application.preferences.PreferencesApplication;
import business.preferences.PreferencesBusinessInterface;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PreferencesApplication Tests")
class PreferencesApplicationTest {

    @Mock
    private PreferencesBusinessInterface preferencesBusiness;

    @InjectMocks
    private PreferencesApplication preferencesApplication;

    @Test
    @DisplayName("getPreference returns value from business layer")
    void getPreference_returnsValueFromBusiness() {
        String key = "language-tag";
        String expectedValue = "it-IT";
        when(preferencesBusiness.getPreferences(key)).thenReturn(expectedValue);

        Object result = preferencesApplication.getPreference(key);

        assertEquals(expectedValue, result);
        verify(preferencesBusiness, times(1)).getPreferences(key);
    }

    @Test
    @DisplayName("getPreference returns null for unknown key")
    void getPreference_returnsNullForUnknownKey() {
        String unknownKey = "unknown-preference";
        when(preferencesBusiness.getPreferences(unknownKey)).thenReturn(null);

        Object result = preferencesApplication.getPreference(unknownKey);

        assertNull(result);
        verify(preferencesBusiness).getPreferences(unknownKey);
    }

    @Test
    @DisplayName("getPreference handles integer values")
    void getPreference_handlesIntegerValues() {
        String key = "cmdLine-columns-num";
        Integer expectedValue = 80;
        when(preferencesBusiness.getPreferences(key)).thenReturn(expectedValue);

        Object result = preferencesApplication.getPreference(key);

        assertEquals(expectedValue, result);
    }

    @Test
    @DisplayName("setPreference delegates to business layer")
    void setPreference_delegatesToBusiness() {
        String key = "logArea-font";
        String value = "Consolas";

        preferencesApplication.setPreference(key, value);

        verify(preferencesBusiness, times(1)).setPreferences(key, value);
    }

    @Test
    @DisplayName("setPreference handles integer value")
    void setPreference_handlesIntegerValue() {
        String key = "outArea-visibleLines-num";
        Integer value = 10;

        preferencesApplication.setPreference(key, value);

        verify(preferencesBusiness).setPreferences(key, value);
    }

    @Test
    @DisplayName("setPreference handles null value")
    void setPreference_handlesNullValue() {
        String key = "some-key";

        preferencesApplication.setPreference(key, null);

        verify(preferencesBusiness).setPreferences(key, null);
    }

    @Test
    @DisplayName("getUserPreferencesDirectoryPath returns path from business")
    void getUserPreferencesDirectoryPath_returnsPathFromBusiness() {
        Path expectedPath = Path.of(System.getProperty("user.home"), ".customFileSystem");
        when(preferencesBusiness.getUserPreferencesDirectoryPath()).thenReturn(expectedPath);

        Path result = preferencesApplication.getUserPreferencesDirectoryPath();

        assertEquals(expectedPath, result);
        verify(preferencesBusiness, times(1)).getUserPreferencesDirectoryPath();
    }

    @Test
    @DisplayName("getPreference with multiple different keys")
    void getPreference_withMultipleDifferentKeys() {
        when(preferencesBusiness.getPreferences("language-tag")).thenReturn("en-EN");
        when(preferencesBusiness.getPreferences("cmdLine-font")).thenReturn("Arial");
        when(preferencesBusiness.getPreferences("outArea-visibleLines-num")).thenReturn("4");

        assertEquals("en-EN", preferencesApplication.getPreference("language-tag"));
        assertEquals("Arial", preferencesApplication.getPreference("cmdLine-font"));
        assertEquals("4", preferencesApplication.getPreference("outArea-visibleLines-num"));

        verify(preferencesBusiness, times(3)).getPreferences(anyString());
    }
}
