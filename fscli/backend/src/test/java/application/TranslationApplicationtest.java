package application;

import application.I18n.TranslationApplication;
import business.I18n.TranslationBusinessInterface;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TranslationApplication Tests")
class TranslationApplicationTest {

    @Mock
    private TranslationBusinessInterface translationBusiness;

    @InjectMocks
    private TranslationApplication translationApplication;

    @Test
    @DisplayName("getTranslation delegates to business layer")
    void getTranslation_delegatesToBusiness() {
        String language = "it-IT";
        String label = "hello";
        String expectedTranslation = "Ciao";

        when(translationBusiness.getSpecificTranslation(language, label)).thenReturn(expectedTranslation);

        String result = translationApplication.getTranslation(language, label);

        assertEquals(expectedTranslation, result);
        verify(translationBusiness, times(1)).getSpecificTranslation(language, label);
    }

    @Test
    @DisplayName("getTranslation returns fallback for missing key")
    void getTranslation_returnsFallbackForMissingKey() {
        String language = "en-EN";
        String label = "unknown.key";
        String fallback = "???unknown.key???";

        when(translationBusiness.getSpecificTranslation(language, label)).thenReturn(fallback);

        String result = translationApplication.getTranslation(language, label);

        assertEquals(fallback, result);
        verify(translationBusiness).getSpecificTranslation(language, label);
    }

    @Test
    @DisplayName("updatePersonalTranslation delegates to business layer")
    void updatePersonalTranslation_delegatesToBusiness() {
        Map<String, Map<String, String>> frontEndMap = new HashMap<>();
        frontEndMap.put("it-IT", Map.of("hello", "Ciao", "goodbye", "Arrivederci"));
        frontEndMap.put("en-EN", Map.of("hello", "Hello", "goodbye", "Goodbye"));

        translationApplication.updatePersonalTranslation(frontEndMap);

        verify(translationBusiness, times(1)).updateTranslationMap(frontEndMap);
    }

    @Test
    @DisplayName("updatePersonalTranslation handles empty map")
    void updatePersonalTranslation_handlesEmptyMap() {
        Map<String, Map<String, String>> emptyMap = new HashMap<>();

        translationApplication.updatePersonalTranslation(emptyMap);

        verify(translationBusiness).updateTranslationMap(emptyMap);
    }

    @Test
    @DisplayName("updatePersonalTranslation handles null map")
    void updatePersonalTranslation_handlesNullMap() {
        translationApplication.updatePersonalTranslation(null);

        verify(translationBusiness).updateTranslationMap(null);
    }

    @Test
    @DisplayName("getTranslation with different languages")
    void getTranslation_withDifferentLanguages() {
        when(translationBusiness.getSpecificTranslation("it-IT", "welcome")).thenReturn("Benvenuto");
        when(translationBusiness.getSpecificTranslation("en-EN", "welcome")).thenReturn("Welcome");
        when(translationBusiness.getSpecificTranslation("de-DE", "welcome")).thenReturn("Willkommen");

        assertEquals("Benvenuto", translationApplication.getTranslation("it-IT", "welcome"));
        assertEquals("Welcome", translationApplication.getTranslation("en-EN", "welcome"));
        assertEquals("Willkommen", translationApplication.getTranslation("de-DE", "welcome"));

        verify(translationBusiness, times(3)).getSpecificTranslation(anyString(), eq("welcome"));
    }
}
