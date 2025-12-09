package model;

import application.I18n.SupportedLanguagesApplication;
import business.I18n.SupportedLanguagesBusiness;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModelInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SupportedLanguagesModelTest {

    private SupportedLanguagesModelInterface model;
    List<String> supportedLanguages = new ArrayList<>();

    @BeforeEach
    void setUp() {
        supportedLanguages.add("en-EN");
        supportedLanguages.add("it-IT");

        SupportedLanguagesBusiness business = new SupportedLanguagesBusiness();
        SupportedLanguagesApplication application = new SupportedLanguagesApplication(business);
        model = new SupportedLanguagesModel(application);
    }

    @Test
    void getLanguagesTest() {
        List<String> result = model.getSupportedLanguages();
        assertNotNull(result);
    }

    @Test
    void getLanguagesNotNullTest() {
        assertNotNull(model.getSupportedLanguages());
    }

}
