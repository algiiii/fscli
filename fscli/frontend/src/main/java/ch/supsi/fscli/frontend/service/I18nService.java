package ch.supsi.fscli.frontend.service;

import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;

import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class I18nService implements II18nService {

    private static I18nService myself;
    private ResourceBundle bundle;
    private Locale currentLocale;

    protected I18nService() {
        loadLanguage();
    }

    public static I18nService getInstance() {
        if (myself == null) {
            myself = new I18nService();
        }
        return myself;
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
            Object pref = PreferencesController.getInstance().getPreference("language-tag");
            if (pref != null) {
                return pref.toString();
            }
        } catch (Exception e) {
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
