package business.I18n;

import dataaccess.I18n.TraslationDAOInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class TranslationBusiness implements TranslationBusinessInterface {

    private final SupportedLanguagesBusinessInterface languagesManagement;
    private final TraslationDAOInterface dao;
    private final Map<String, Map<String, String>> translationMap = new HashMap<>();

    @Inject
    public TranslationBusiness(TraslationDAOInterface dao, SupportedLanguagesBusinessInterface languagesManagement) {
        this.dao = dao;
        this.languagesManagement = languagesManagement;
    }

    private List<String> loadSupportedLanguages() {
        return languagesManagement.getSupportedLanguages();
    }

    public void insertNewMap(Map<String, Map<String, String>> map) {
        for (Map.Entry<String, Map<String, String>> entry : map.entrySet()) {
            String outerkey = entry.getKey();
            Map<String, String> sourceInner = entry.getValue();
            translationMap.merge(
                    outerkey,
                    new HashMap<>(sourceInner),
                    (existingInner, newInner) -> {
                        existingInner.putAll(newInner);
                        return existingInner;
                    }
            );
        }
    }

    private void setUpTranslationMap() {
        updateDAOLanguages();
        loadDefaultTranslationFromBackEnd();
    }

    private void updateDAOLanguages() {
        dao.setSupportedLanguages(loadSupportedLanguages());
    }

    private void loadDefaultTranslationFromBackEnd() {
        insertNewMap(dao.populateLocalization());
    }

    @Override
    public void updateTranslationMap(Map<String, Map<String, String>> frontEndMap) {
        insertNewMap(frontEndMap);
    }

    @Override
    public String getSpecificTranslation(String language, String label) {
        setUpTranslationMap();
        Map<String, String> translations = translationMap.get(language);
        if (translations == null)
            return "???" + label + "???";
        return translations.getOrDefault(label, "??? " + label + " ???");
    }
}
