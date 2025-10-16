package presentation;

import business.PreferencesModel;

public class PreferencesServiceImpl implements PreferencesService {


    private static PreferencesServiceImpl instance;
    private final PreferencesModel preferencesModel;


    private PreferencesServiceImpl() {
        this.preferencesModel = PreferencesModel.getInstance();
    }

    public static PreferencesServiceImpl getInstance() {
        if (instance == null) {
            instance = new PreferencesServiceImpl();
        }
        return instance;
    }

    @Override
    public Object getPreference(String key) {
        return null;
    }

    @Override
    public void setPreference(String key, Object value) {

    }

    @Override
    public void savePreferences() {

    }
}
