package dataaccess;

import com.google.inject.Inject;
import dataaccess.I18n.TranslationDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class TranslationDAOTest {
    @Inject
    private TranslationDAO dao;


    @BeforeEach
    void setUp() {


    }

    @Test
    void supportedLanguagesNotNull() {

    }
}
