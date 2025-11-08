package application.I18n;

import business.I18n.TranslationBusiness;
import business.I18n.TranslationBusinessInterface;

import java.util.List;
import java.util.Map;

public class TranslationApplication implements TranslationApplicationInterface {
    private static TranslationApplication mySelf;
    private TranslationBusinessInterface model;

    public TranslationApplication() {
    }

    public static TranslationApplication getInstance() {
        if (mySelf == null) {
            mySelf = new TranslationApplication();
            mySelf.initialize();
        }
        return mySelf;
    }

    private void initialize() {
        this.model = TranslationBusiness.getInstance();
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
