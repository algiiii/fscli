package business.I18n;

import java.util.ArrayList;
import java.util.List;

public class SupportedLanguagesBusiness implements SupportedLanguagesBusinessInterface {
    private static SupportedLanguagesBusiness mySelf;
    private List<String> supportedLanguages;

    public static SupportedLanguagesBusiness getInstance() {
        if (mySelf == null) {
            mySelf = new SupportedLanguagesBusiness();

        }
        return mySelf;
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
