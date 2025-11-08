package application.I18n;

import business.I18n.SupportedLanguagesBusiness;
import business.I18n.SupportedLanguagesBusinessInterface;


import java.util.List;

public class SupportedLanguagesApplication implements SupportedLanguagesApplicationInterface {
    private SupportedLanguagesBusinessInterface model;
    public static SupportedLanguagesApplication mySelf;

    public static SupportedLanguagesApplication getInstance() {
        if (mySelf == null) {

            mySelf = new SupportedLanguagesApplication();
            mySelf.initialize();

        }
        return mySelf;
    }

    private void initialize() {
        model = SupportedLanguagesBusiness.getInstance();
    }


    @Override
    public void updateSupportedLanguages(List<String> listFromFrontEnd) {
        model.setSupportedLanguages(listFromFrontEnd);
    }

    @Override
    public List<String> getSupportedLanguages() {
        return model.getSupportedLanguages();
    }


}
