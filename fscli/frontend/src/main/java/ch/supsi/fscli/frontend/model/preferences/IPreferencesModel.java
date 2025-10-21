package ch.supsi.fscli.frontend.model.preferences;

import java.nio.file.Path;

public interface IPreferencesModel {
    void setPreferences(String value, Object obj);

    Object getPreferences(String key);

    Path getUserPreferencesDirectoryPath();
}
