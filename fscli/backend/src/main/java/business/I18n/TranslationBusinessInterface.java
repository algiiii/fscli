package business.I18n;

import com.google.inject.ImplementedBy;

import java.util.Map;

@ImplementedBy(TranslationBusiness.class)
public interface TranslationBusinessInterface {

    void updateTranslationMap(Map<String, Map<String, String>> frontEndMap);

    String getSpecificTranslation(String language, String label);
}
