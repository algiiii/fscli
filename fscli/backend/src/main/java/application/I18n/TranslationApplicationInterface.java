package application.I18n;

import com.google.inject.ImplementedBy;

import java.util.List;
import java.util.Map;

@ImplementedBy(TranslationApplication.class)
public interface TranslationApplicationInterface {


    void updatePersonalTranslation(Map<String, Map<String, String>> frontEndMap);

    //Funzione per ottenere la traduzione in base a lingua e traduzione
    String getTranslation(String language, String label);

}
