package application.I18n;

import java.util.List;
import java.util.Map;

public interface TranslationApplicationInterface {


    void updatePersonalTranslation(Map<String, Map<String, String>> frontEndMap);

    //Funzione per ottenere la traduzione in base a lingua e traduzione
    String getTranslation(String language, String label);

}
