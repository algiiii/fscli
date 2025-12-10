package business.I18n;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import dataaccess.I18n.TraslationDAOInterface;
import business.I18n.SupportedLanguagesBusinessInterface;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Singleton
public class TranslationBusiness implements TranslationBusinessInterface {

    private final SupportedLanguagesBusinessInterface languagesManagement;
    private final TraslationDAOInterface dao;
    private final Map<String, Map<String, String>> translationMap = new HashMap<>();

    // Guice inietterà qui le implementazioni concrete configurate nel Modulo
    @Inject
    public TranslationBusiness(SupportedLanguagesBusinessInterface languagesManagement, TraslationDAOInterface dao) {
        this.languagesManagement = languagesManagement;
        this.dao = dao;

        // Inizializza la mappa appena il Singleton viene creato
        setUpTranslationMap();
    }

    private List<String> loadSupportedLanguages() {
        return languagesManagement.getSupportedLanguages();
    }

    public void insertNewMap(Map<String, Map<String, String>> map) {
        if (map == null) return; // Controllo di sicurezza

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
        // NOTA: Ho rimosso la chiamata a setUpTranslationMap() da qui.
        // Essendo un Singleton, i dati vengono caricati una volta sola nel costruttore.
        // Se la lasciassi qui, ricaricheresti tutto il DB ogni volta che chiedi una traduzione (poco performante).

        Map<String, String> translations = translationMap.get(language);
        if (translations == null)
            return "???" + label + "???";
        return translations.getOrDefault(label, "??? " + label + " ???");
    }
}