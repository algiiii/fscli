package model;

import application.I18n.SupportedLanguagesApplicationInterface;
import ch.supsi.fscli.frontend.model.I18n.ISupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SupportedLanguagesModelTest {

    @Mock
    private SupportedLanguagesApplicationInterface backEnd;

    private ISupportedLanguagesModel model;
    private List<String> supportedLanguages;

    @BeforeEach
    void setUp() {
        supportedLanguages = new ArrayList<>();
        supportedLanguages.add("en-EN");
        supportedLanguages.add("it-IT");
        supportedLanguages.add("de-DE");

        // Create model with mocked backend
        model = new SupportedLanguagesModel(backEnd);
    }

    @Test
    void getLanguagesTest() {
        // Setup mock to return expected languages
        when(backEnd.getSupportedLanguages()).thenReturn(supportedLanguages);

        List<String> result = model.getSupportedLanguages();

        assertEquals(supportedLanguages, result);
        verify(backEnd).updateSupportedLanguages(anyList());
        verify(backEnd).getSupportedLanguages();
    }

    @Test
    void getLanguagesNotNullTest() {
        when(backEnd.getSupportedLanguages()).thenReturn(supportedLanguages);

        assertNotNull(model.getSupportedLanguages());
    }

    @Test
    void getSupportedLanguagesCallsBackend() {
        when(backEnd.getSupportedLanguages()).thenReturn(supportedLanguages);

        model.getSupportedLanguages();

        verify(backEnd).updateSupportedLanguages(anyList());
        verify(backEnd).getSupportedLanguages();
    }
}
