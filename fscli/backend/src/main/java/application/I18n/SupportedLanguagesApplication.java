package application.I18n;

import business.I18n.SupportedLanguagesBusiness;
import business.I18n.SupportedLanguagesBusinessInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;


import java.util.List;

@Singleton
public class SupportedLanguagesApplication implements SupportedLanguagesApplicationInterface {

    private final SupportedLanguagesBusinessInterface model;

    @Inject
    public SupportedLanguagesApplication(SupportedLanguagesBusinessInterface model) {
        this.model = model;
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
