package business;

import business.I18n.SupportedLanguagesBusinessInterface;
import business.I18n.TranslationBusiness;
import dataaccess.I18n.TraslationDAOInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TranslationBusiness Tests")
class TranslationBusinessMockTest {

    @Mock
    private SupportedLanguagesBusinessInterface languagesManagement;

    @Mock
    private TraslationDAOInterface dao;

    private TranslationBusiness translationBusiness;

    @BeforeEach
    void setUp() {
        // Setup mock behavior for constructor initialization
        List<String> supportedLanguages = Arrays.asList("it-IT", "en-EN");
        when(languagesManagement.getSupportedLanguages()).thenReturn(supportedLanguages);

        Map<String, Map<String, String>> initialTranslations = new HashMap<>();
        initialTranslations.put("it-IT", new HashMap<>(Map.of("hello", "Ciao", "goodbye", "Arrivederci")));
        initialTranslations.put("en-EN", new HashMap<>(Map.of("hello", "Hello", "goodbye", "Goodbye")));
        when(dao.populateLocalization()).thenReturn(initialTranslations);

        translationBusiness = new TranslationBusiness(languagesManagement, dao);
    }

    @Nested
    @DisplayName("Initialization Tests")
    class InitializationTests {

        @Test
        @DisplayName("constructor loads supported languages")
        void constructor_loadsSupportedLanguages() {
            verify(languagesManagement).getSupportedLanguages();
        }

        @Test
        @DisplayName("constructor sets DAO supported languages")
        void constructor_setsDAOSupportedLanguages() {
            verify(dao).setSupportedLanguages(anyList());
        }

        @Test
        @DisplayName("constructor populates translations from DAO")
        void constructor_populatesTranslationsFromDAO() {
            verify(dao).populateLocalization();
        }
    }

    @Nested
    @DisplayName("Get Translation Tests")
    class GetTranslationTests {

        @Test
        @DisplayName("getSpecificTranslation returns correct translation")
        void getSpecificTranslation_returnsCorrectTranslation() {
            String result = translationBusiness.getSpecificTranslation("it-IT", "hello");

            assertEquals("Ciao", result);
        }

        @Test
        @DisplayName("getSpecificTranslation returns fallback for missing language")
        void getSpecificTranslation_returnsFallbackForMissingLanguage() {
            String result = translationBusiness.getSpecificTranslation("fr-FR", "hello");

            assertEquals("???hello???", result);
        }

        @Test
        @DisplayName("getSpecificTranslation returns fallback for missing key")
        void getSpecificTranslation_returnsFallbackForMissingKey() {
            String result = translationBusiness.getSpecificTranslation("it-IT", "unknown");

            assertEquals("??? unknown ???", result);
        }

        @Test
        @DisplayName("getSpecificTranslation works with different languages")
        void getSpecificTranslation_worksWithDifferentLanguages() {
            assertEquals("Ciao", translationBusiness.getSpecificTranslation("it-IT", "hello"));
            assertEquals("Hello", translationBusiness.getSpecificTranslation("en-EN", "hello"));
        }
    }

    @Nested
    @DisplayName("Update Translation Tests")
    class UpdateTranslationTests {

        @Test
        @DisplayName("updateTranslationMap adds new translations")
        void updateTranslationMap_addsNewTranslations() {
            Map<String, Map<String, String>> newMap = new HashMap<>();
            newMap.put("it-IT", Map.of("welcome", "Benvenuto"));

            translationBusiness.updateTranslationMap(newMap);

            assertEquals("Benvenuto", translationBusiness.getSpecificTranslation("it-IT", "welcome"));
        }

        @Test
        @DisplayName("updateTranslationMap preserves existing translations")
        void updateTranslationMap_preservesExistingTranslations() {
            Map<String, Map<String, String>> newMap = new HashMap<>();
            newMap.put("it-IT", Map.of("welcome", "Benvenuto"));

            translationBusiness.updateTranslationMap(newMap);

            // Original translations should still work
            assertEquals("Ciao", translationBusiness.getSpecificTranslation("it-IT", "hello"));
        }

        @Test
        @DisplayName("updateTranslationMap adds new language")
        void updateTranslationMap_addsNewLanguage() {
            Map<String, Map<String, String>> newMap = new HashMap<>();
            newMap.put("de-DE", Map.of("hello", "Hallo"));

            translationBusiness.updateTranslationMap(newMap);

            assertEquals("Hallo", translationBusiness.getSpecificTranslation("de-DE", "hello"));
        }

        @Test
        @DisplayName("updateTranslationMap handles null map")
        void updateTranslationMap_handlesNullMap() {
            assertDoesNotThrow(() -> translationBusiness.updateTranslationMap(null));
        }

        @Test
        @DisplayName("updateTranslationMap handles empty map")
        void updateTranslationMap_handlesEmptyMap() {
            assertDoesNotThrow(() -> translationBusiness.updateTranslationMap(new HashMap<>()));
        }
    }

    @Nested
    @DisplayName("Insert New Map Tests")
    class InsertNewMapTests {

        @Test
        @DisplayName("insertNewMap merges translations correctly")
        void insertNewMap_mergesTranslationsCorrectly() {
            Map<String, Map<String, String>> additionalMap = new HashMap<>();
            additionalMap.put("it-IT", Map.of("morning", "Buongiorno"));
            additionalMap.put("en-EN", Map.of("morning", "Good morning"));

            translationBusiness.insertNewMap(additionalMap);

            assertEquals("Buongiorno", translationBusiness.getSpecificTranslation("it-IT", "morning"));
            assertEquals("Good morning", translationBusiness.getSpecificTranslation("en-EN", "morning"));
            // Original still works
            assertEquals("Ciao", translationBusiness.getSpecificTranslation("it-IT", "hello"));
        }

        @Test
        @DisplayName("insertNewMap overwrites existing keys")
        void insertNewMap_overwritesExistingKeys() {
            Map<String, Map<String, String>> updateMap = new HashMap<>();
            updateMap.put("it-IT", Map.of("hello", "Salve"));

            translationBusiness.insertNewMap(updateMap);

            assertEquals("Salve", translationBusiness.getSpecificTranslation("it-IT", "hello"));
        }
    }
}
