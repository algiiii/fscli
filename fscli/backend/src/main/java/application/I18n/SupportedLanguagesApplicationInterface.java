package application.I18n;

import com.google.inject.ImplementedBy;

import java.util.List;

@ImplementedBy(SupportedLanguagesApplication.class)
public interface SupportedLanguagesApplicationInterface {
    void updateSupportedLanguages(List<String> listFromFrontEnd);

    List<String> getSupportedLanguages();

}
