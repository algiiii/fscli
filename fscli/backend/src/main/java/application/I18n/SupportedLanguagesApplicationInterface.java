package application.I18n;

import java.util.List;

public interface SupportedLanguagesApplicationInterface {
    void updateSupportedLanguages(List<String> listFromFrontEnd);

    List<String> getSupportedLanguages();

}
