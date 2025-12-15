package ch.supsi.fscli.frontend.controller.preferences;

public interface IPreferencesController {
    void setPreference(String value, Object object);

    Object getPreference(String value);


}

