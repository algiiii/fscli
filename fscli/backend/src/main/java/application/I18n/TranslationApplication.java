package application.I18n;

import business.I18n.TranslationBusiness;
import business.I18n.TranslationBusinessInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;
import java.util.Map;

@Singleton
public class TranslationApplication implements TranslationApplicationInterface {
    private final TranslationBusinessInterface model;

    @Inject
    public TranslationApplication(TranslationBusinessInterface model) {
        this.model = model;
    }


    @Override
    public void updatePersonalTranslation(Map<String, Map<String, String>> frontEndMap) {
        model.updateTranslationMap(frontEndMap);
    }

    @Override
    public String getTranslation(String language, String label) {
        return model.getSpecificTranslation(language, label);
    }
}
