package ch.supsi.fscli.frontend.controller.preferences;

import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class PreferencesController implements IPreferencesController {
    private final IPreferencesModel model;

    @Inject
    public PreferencesController(IPreferencesModel model) {
        this.model = model;
    }


    @Override
    public Object getPreference(String key) {
        return model.getPreference(key);
    }

    @Override
    public void setPreference(String key, Object value) {

        model.setPreference(key, value);

    }


}
