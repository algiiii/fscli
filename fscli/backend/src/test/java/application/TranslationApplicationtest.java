package application;

import application.I18n.TranslationApplication;
import business.I18n.SupportedLanguagesBusiness;
import business.I18n.TranslationBusiness;
import dataaccess.I18n.TranslationDAO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class TranslationApplicationtest {
    private static TranslationApplication app;

    @BeforeAll
    static void setUp() {
        TranslationDAO dao = new TranslationDAO();
        SupportedLanguagesBusiness languagesBusiness = new SupportedLanguagesBusiness();
        TranslationBusiness business = new TranslationBusiness(dao, languagesBusiness);
        app = new TranslationApplication(business);
    }

    @Test
    void testUpdateAndGetTranlsation() {
        Map<String, Map<String, String>> map = new HashMap<>();
        map.put("it-IT", Map.of("hello", "Ciao"));
        app.updatePersonalTranslation(map);
        String result = app.getTranslation("it-IT", "hello");
        assertEquals("Ciao", result);
    }

    @Test
    void testDependencyInjection() {
        assertNotNull(app);
    }
}
