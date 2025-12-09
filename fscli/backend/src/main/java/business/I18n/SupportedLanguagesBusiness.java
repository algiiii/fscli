package business.I18n;

import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.List;

@Singleton
public class SupportedLanguagesBusiness implements SupportedLanguagesBusinessInterface {

    private List<String> supportedLanguages;

    @Override
    public void setSupportedLanguages(List<String> list) {
        supportedLanguages = new ArrayList<>(list);
    }

    @Override
    public List<String> getSupportedLanguages() {
        return supportedLanguages;
    }
}
