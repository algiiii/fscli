package business.I18n;

import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class SupportedLanguagesBusiness implements SupportedLanguagesBusinessInterface {
    private List<String> supportedLanguages;

    public SupportedLanguagesBusiness() {
        // Inizializzazione se necessaria, altrimenti vuoto
    }

    //devono essere richiamate da front-end per fare in modo che le funzioni vengano chiamate, quindi non sia null.
    //serve per prendere le
    @Override
    public void setSupportedLanguages(List<String> list) {
        supportedLanguages = new ArrayList<>(list);
    }


    @Override
    public List<String> getSupportedLanguages() {

        //TODO capire come implementare il controllo se vuoto
        return supportedLanguages;
    }


}
