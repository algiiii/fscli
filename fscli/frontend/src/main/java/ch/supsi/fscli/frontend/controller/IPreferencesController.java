package ch.supsi.fscli.frontend.controller;

public interface IPreferencesController {
    void setPreferences(String value, Object object);

    Object getPreferences(String value);


}

