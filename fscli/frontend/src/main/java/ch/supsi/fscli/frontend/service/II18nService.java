package ch.supsi.fscli.frontend.service;

import java.util.Locale;

public interface II18nService {
    String get(String key);
    String get(String key, Object... args);
    Locale getCurrentLocale();
    String getCurrentLanguageTag();
}

