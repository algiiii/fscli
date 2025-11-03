package ch.supsi.fscli.frontend.model.preferences;

import java.nio.file.Path;

public interface IPreferencesModel {
    void setPreference(String value, Object obj);

    Object getPreference(String key);

    Path getUserPreferencesDirectoryPath();
}
