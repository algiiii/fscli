package application.preferences;

import business.PreferencesBusiness;
import business.PreferencesBusinessInterface;
import dataaccess.PreferencesDataAccessInterface;

import java.nio.file.Path;

//questa class epoi verrà usata nel mainFX per prendere le varie preferenze
public class PreferencesApplication implements PreferencesApplicationInterface {

    private static PreferencesApplication mySelf;
    private PreferencesBusinessInterface preferenceModel;

    public static PreferencesApplication getInstance() {
        if (mySelf == null) {
            mySelf = new PreferencesApplication();
            mySelf.initialize();
        }
        return mySelf;
    }

    private void initialize() {
        //TODO
        //altro metodo passo un interfacciaBusiness e poi faccio = a param, non so se cosi può funzionre
        this.preferenceModel = PreferencesBusiness.getInstance();
    }


    @Override
    public Object getPreference(String key) {
        return this.preferenceModel.getPreferences(key);
    }

    @Override
    public void setPreference(String key, Object value) {
        this.preferenceModel.setPreferences(key, value);
    }

    @Override
    public Path getUserPreferencesDirectoryPath() {
        return this.preferenceModel.getUserPreferencesDirectoryPath();
    }
}
