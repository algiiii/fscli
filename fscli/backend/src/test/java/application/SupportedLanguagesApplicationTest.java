package application;

import application.I18n.SupportedLanguagesApplication;
import business.I18n.SupportedLanguagesBusinessInterface;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("SupportedLanguagesApplication Tests")
class SupportedLanguagesApplicationTest {

    @Mock
    private SupportedLanguagesBusinessInterface supportedLanguagesBusiness;

    @InjectMocks
    private SupportedLanguagesApplication supportedLanguagesApplication;

    @Test
    @DisplayName("getSupportedLanguages returns list from business layer")
    void getSupportedLanguages_returnsListFromBusiness() {
        List<String> expectedLanguages = Arrays.asList("it-IT", "en-EN", "de-DE");
        when(supportedLanguagesBusiness.getSupportedLanguages()).thenReturn(expectedLanguages);

        List<String> result = supportedLanguagesApplication.getSupportedLanguages();

        assertEquals(expectedLanguages, result);
        assertEquals(3, result.size());
        assertTrue(result.contains("it-IT"));
        assertTrue(result.contains("en-EN"));
        assertTrue(result.contains("de-DE"));
        verify(supportedLanguagesBusiness, times(1)).getSupportedLanguages();
    }

    @Test
    @DisplayName("getSupportedLanguages returns empty list when none configured")
    void getSupportedLanguages_returnsEmptyListWhenNoneConfigured() {
        when(supportedLanguagesBusiness.getSupportedLanguages()).thenReturn(Collections.emptyList());

        List<String> result = supportedLanguagesApplication.getSupportedLanguages();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(supportedLanguagesBusiness).getSupportedLanguages();
    }

    @Test
    @DisplayName("updateSupportedLanguages delegates to business layer")
    void updateSupportedLanguages_delegatesToBusiness() {
        List<String> languagesToUpdate = Arrays.asList("fr-FR", "es-ES");

        supportedLanguagesApplication.updateSupportedLanguages(languagesToUpdate);

        verify(supportedLanguagesBusiness, times(1)).setSupportedLanguages(languagesToUpdate);
    }

    @Test
    @DisplayName("updateSupportedLanguages handles empty list")
    void updateSupportedLanguages_handlesEmptyList() {
        List<String> emptyList = Collections.emptyList();

        supportedLanguagesApplication.updateSupportedLanguages(emptyList);

        verify(supportedLanguagesBusiness).setSupportedLanguages(emptyList);
    }

    @Test
    @DisplayName("updateSupportedLanguages handles single language")
    void updateSupportedLanguages_handlesSingleLanguage() {
        List<String> singleLanguage = Collections.singletonList("en-GB");

        supportedLanguagesApplication.updateSupportedLanguages(singleLanguage);

        verify(supportedLanguagesBusiness).setSupportedLanguages(singleLanguage);
    }

    @Test
    @DisplayName("getSupportedLanguages returns null when business returns null")
    void getSupportedLanguages_returnsNullWhenBusinessReturnsNull() {
        when(supportedLanguagesBusiness.getSupportedLanguages()).thenReturn(null);

        List<String> result = supportedLanguagesApplication.getSupportedLanguages();

        assertNull(result);
        verify(supportedLanguagesBusiness).getSupportedLanguages();
    }
}
