package application.I18n;

import com.google.inject.ImplementedBy;

import java.util.List;

public interface SupportedLanguagesApplicationInterface {
    void updateSupportedLanguages(List<String> listFromFrontEnd);

    List<String> getSupportedLanguages();

}
