package application;

import application.I18n.TranslationApplication;
import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Inject;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class TranslationApplicationTest {
    @Inject
    private static TranslationApplication app;

    @BeforeEach
    void setUp() {
        Guice.createInjector(new FSModule()).injectMembers(this);
    }

    @Test
    void testUpdateAndGetTranlsation() {
        Map<String, Map<String, String>> map = new HashMap<>();
        map.put("it-IT", Map.of("hello", "Ciao"));
        app.updatePersonalTranslation(map);
        String result = app.getTranslation("it-IT", "hello");
        assertEquals("Ciao", result);
    }


}
