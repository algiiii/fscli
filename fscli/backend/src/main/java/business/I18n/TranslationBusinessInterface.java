package business.I18n;

import java.util.Map;

public interface TranslationBusinessInterface {

    void updateTranslationMap(Map<String, Map<String, String>> frontEndMap);

    String getSpecificTranslation(String language, String label);
}
