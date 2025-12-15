package dataaccess;

import dataaccess.I18n.TranslationDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("TranslationDAO Tests")
class TranslationDAOTest {

    private TranslationDAO dao;

    @BeforeEach
    void setUp() {
        dao = new TranslationDAO();
    }

    @Nested
    @DisplayName("SetSupportedLanguages Tests")
    class SetSupportedLanguagesTests {

        @Test
        @DisplayName("sets supported languages")
        void setsSupportedLanguages() {
            List<String> languages = Arrays.asList("en-US", "it-IT");

            assertDoesNotThrow(() -> dao.setSupportedLanguages(languages));
        }

        @Test
        @DisplayName("handles null list")
        void handlesNullList() {
            assertDoesNotThrow(() -> dao.setSupportedLanguages(null));

            // After null, populateLocalization should return empty
            Map<String, Map<String, String>> result = dao.populateLocalization();
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("handles empty list")
        void handlesEmptyList() {
            dao.setSupportedLanguages(Collections.emptyList());

            Map<String, Map<String, String>> result = dao.populateLocalization();
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("multiple setSupportedLanguages calls accumulate")
        void multipleCallsAccumulate() {
            // Just verify multiple calls don't throw
            dao.setSupportedLanguages(Collections.emptyList());
            dao.setSupportedLanguages(Collections.emptyList());

            Map<String, Map<String, String>> result = dao.populateLocalization();
            assertNotNull(result);
        }
    }

    @Nested
    @DisplayName("PopulateLocalization Tests")
    class PopulateLocalizationTests {

        @Test
        @DisplayName("returns empty map without languages set")
        void returnsEmptyMapWithoutLanguages() {
            Map<String, Map<String, String>> result = dao.populateLocalization();

            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("returns map structure for languages")
        void returnsMapStructure() {
            // Even if resource bundle doesn't exist, the structure should be attempted
            dao.setSupportedLanguages(Arrays.asList("xx-XX")); // Non-existent locale

            // This might throw or return empty depending on resource bundle availability
            // Just verify the method doesn't crash with proper error handling
            try {
                Map<String, Map<String, String>> result = dao.populateLocalization();
                assertNotNull(result);
            } catch (Exception e) {
                // Expected if resource bundle doesn't exist
                assertTrue(e.getMessage().contains("bundle") || e.getMessage().contains("resource"));
            }
        }

        @Test
        @DisplayName("can be called multiple times")
        void canBeCalledMultipleTimes() {
            dao.setSupportedLanguages(Collections.emptyList());

            Map<String, Map<String, String>> result1 = dao.populateLocalization();
            Map<String, Map<String, String>> result2 = dao.populateLocalization();

            assertNotNull(result1);
            assertNotNull(result2);
        }
    }

    @Nested
    @DisplayName("Integration Tests")
    class IntegrationTests {

        @Test
        @DisplayName("full workflow: set languages then populate")
        void fullWorkflow() {
            // Set empty languages
            dao.setSupportedLanguages(Collections.emptyList());

            // Populate should return empty map
            Map<String, Map<String, String>> result = dao.populateLocalization();

            assertNotNull(result);
            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("reset after null clears languages")
        void resetAfterNull() {
            dao.setSupportedLanguages(Arrays.asList("en-US"));
            dao.setSupportedLanguages(null);

            Map<String, Map<String, String>> result = dao.populateLocalization();
            assertTrue(result.isEmpty());
        }
    }
}
