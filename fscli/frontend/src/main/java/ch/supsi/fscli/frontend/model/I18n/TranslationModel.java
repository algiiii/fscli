package ch.supsi.fscli.frontend.model.I18n;

import application.I18n.TranslationApplicationInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.*;
import java.util.stream.Collectors;

@Singleton
public class TranslationModel implements TranslationModelInterface {

    private final TranslationApplicationInterface backEnd;
    private final SupportedLanguagesModelInterface supportedLanguagesModel;
    private boolean loaded = false;

    @Inject
    public TranslationModel(TranslationApplicationInterface backEnd, SupportedLanguagesModelInterface supportedLanguagesModel) {
        this.backEnd = backEnd;
        this.supportedLanguagesModel = supportedLanguagesModel;
    }

    private List<String> getSupportedLanguages() {
        return supportedLanguagesModel.getSupportedLanguages();
    }

    private void feedWithPersonalTranslation() {
        loaded = true;
        backEnd.updatePersonalTranslation(getPersonalTranslationsMap());
    }

    private Map<String, Map<String, String>> getPersonalTranslationsMap() {
        Map<String, Map<String, String>> translationMap = new HashMap<>();
        List<String> supportedLanguages = getSupportedLanguages();
        for (String tmp : supportedLanguages) {
            ResourceBundle defaultProperties = ResourceBundle.getBundle("messages", Locale.forLanguageTag(tmp));
            translationMap.put(tmp, resourceBundleToMap(defaultProperties));
        }
        return translationMap;
    }

    private Map<String, String> resourceBundleToMap(ResourceBundle resourceBundle) {
        return resourceBundle.keySet().stream().collect(Collectors.toMap(k -> k, resourceBundle::getString));
    }

    @Override
    public String getTranslation(String language, String key) {
        if (!loaded)
            feedWithPersonalTranslation();
        return backEnd.getTranslation(language, key);
    }
}
