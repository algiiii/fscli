package ch.supsi.fscli.frontend.service;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

@Singleton
public class I18nService implements II18nService {

    private ResourceBundle bundle;
    private Locale currentLocale;
    private final IPreferencesController preferencesController;

    @Inject
    public I18nService(IPreferencesController preferencesController) {
        this.preferencesController = preferencesController;
        loadLanguage();
    }

    private void loadLanguage() {
        String languageTag = getLanguageTagFromPreferences();
        currentLocale = Locale.forLanguageTag(languageTag.replace("_", "-"));
        try {
            bundle = ResourceBundle.getBundle("messages", currentLocale);
        } catch (MissingResourceException e) {
            currentLocale = Locale.forLanguageTag("en-EN");
            bundle = ResourceBundle.getBundle("messages", currentLocale);
        }
    }

    private String getLanguageTagFromPreferences() {
        Object pref = preferencesController.getPreference("language-tag");
        if (pref != null) {
            return pref.toString();
        }
        return "en-EN";
    }

    @Override
    public String get(String key) {
        try {
            return bundle.getString(key);
        } catch (MissingResourceException e) {
            return "???" + key + "???";
        }
    }

    @Override
    public String get(String key, Object... args) {
        String pattern = get(key);
        return String.format(pattern, args);
    }

    @Override
    public Locale getCurrentLocale() {
        return currentLocale;
    }

    @Override
    public String getCurrentLanguageTag() {
        return currentLocale.toLanguageTag().replace("-", "_");
    }
}
