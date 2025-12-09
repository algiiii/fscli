package application.preferences;

import business.preferences.PreferencesBusiness;
import business.preferences.PreferencesBusinessInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.nio.file.Path;

//questa class epoi verrà usata nel mainFX per prendere le varie preferenze
@Singleton
public class PreferencesApplication implements PreferencesApplicationInterface {

    private final PreferencesBusinessInterface preferenceModel;

    @Inject
    public PreferencesApplication(PreferencesBusinessInterface preferenceModel) {
        this.preferenceModel = preferenceModel;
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
