package business;

import business.I18n.SupportedLanguagesBusiness;
import business.I18n.TranslationBusiness;
import dataaccess.I18n.TranslationDAO;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class TranslationBusinessTest {
    static private TranslationBusiness business;

    @BeforeAll
    static void setUp() {
        TranslationDAO dao = new TranslationDAO();
        SupportedLanguagesBusiness languagesBusiness = new SupportedLanguagesBusiness();
        business = new TranslationBusiness(dao, languagesBusiness);
    }

    @Test
    void insertNewMapMerge() {
        Map<String, Map<String, String>> m1 = new HashMap<>();
        m1.put("it-IT", Map.of("hello", "Ciao"));

        Map<String, Map<String, String>> m2 = new HashMap<>();
        m2.put("en-EN", Map.of("key1", "Chiave1"));
        business.insertNewMap(m1);
        business.insertNewMap(m2);
        assertEquals("Ciao", business.getSpecificTranslation("it-IT", "hello"));
        assertEquals("Chiave1", business.getSpecificTranslation("en-EN", "key1"));
    }
}
