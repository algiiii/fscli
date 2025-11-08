package dataaccess;

import dataaccess.I18n.TranslationDAO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TranslationDAOTest {

    private TranslationDAO dao;


    @BeforeEach
    void setUp() {
        dao = TranslationDAO.getInstance();

    }

    @Test
    void supportedLanguagesNotNull() {
   
    }
}
