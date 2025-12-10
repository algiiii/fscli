package application;

import application.I18n.TranslationApplication;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class TranslationApplicationtest {
    private static TranslationApplication app;

    @BeforeAll
    static void setUp() {
        //app = TranslationApplication.getInstance();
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
    void testSingletonInit() {

        //TranslationApplication a1 = TranslationApplication.getInstance();
        //TranslationApplication a2 = TranslationApplication.getInstance();
        //assertEquals(a1, a2);
    }

}
