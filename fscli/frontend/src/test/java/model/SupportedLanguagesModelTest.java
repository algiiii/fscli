package model;


import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModelInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class SupportedLanguagesModelTest {

    private SupportedLanguagesModelInterface model;
    List<String> supportedLanguages = new ArrayList<>();

    @BeforeEach
    void setUp() {
      
        supportedLanguages.add("en-EN");
        supportedLanguages.add("it-IT");
        supportedLanguages.add("de-DE");


    }

    //fareMeglio
    @Test
    void getLanguagesTest() {
        assertEquals(supportedLanguages, model.getSupportedLanguages());
    }

    @Test
    void getLanguagesNotNullTest() {
        assertNotNull(model.getSupportedLanguages());
    }

}
