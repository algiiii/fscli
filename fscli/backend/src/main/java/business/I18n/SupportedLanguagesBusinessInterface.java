package business.I18n;

import com.google.inject.ImplementedBy;

import java.util.List;

@ImplementedBy(SupportedLanguagesBusiness.class)
public interface SupportedLanguagesBusinessInterface {
    void setSupportedLanguages(List<String> list);

    List<String> getSupportedLanguages();
}

