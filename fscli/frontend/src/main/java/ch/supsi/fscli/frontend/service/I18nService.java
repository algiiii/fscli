package ch.supsi.fscli.frontend.service;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

@Singleton
public class I18nService {

    private final IPreferencesController preferencesController;
    private ResourceBundle bundle;
    private Locale currentLocale;

    @Inject
    public I18nService(IPreferencesController preferencesController) {
        this.preferencesController = preferencesController;
        loadLanguage();
    }

    private void loadLanguage() {
        String languageTag = getLanguageTagFromPreferences();
        String[] parts = languageTag.replace("-", "_").split("_");
        if (parts.length >= 2) {
            currentLocale = new Locale(parts[0], parts[1]);
        } else {
            currentLocale = new Locale(parts[0]);
        }
        try {
            bundle = ResourceBundle.getBundle("messages", currentLocale);
        } catch (MissingResourceException e) {
            currentLocale = new Locale("en", "EN");
            bundle = ResourceBundle.getBundle("messages", currentLocale);
        }
    }

    private String getLanguageTagFromPreferences() {
        try {
            Object pref = preferencesController.getPreference("language-tag");
            if (pref != null) {
                return pref.toString();
            }
        } catch (Exception e) {
        }
        return "en-EN";
    }

    public String get(String key) {
        try {
            return bundle.getString(key);
        } catch (MissingResourceException e) {
            return "???" + key + "???";
        }
    }

    public String get(String key, Object... args) {
        String pattern = get(key);
        return String.format(pattern, args);
    }

    public Locale getCurrentLocale() {
        return currentLocale;
    }

    public String getCurrentLanguageTag() {
        return currentLocale.toLanguageTag().replace("-", "_");
    }
}
