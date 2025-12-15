package dataaccess.I18n;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.*;
import java.util.stream.Collectors;

@Singleton
public class TranslationDAO implements TraslationDAOInterface {
    private List<String> supportedLanguages = new ArrayList<>();

    @Inject
    public TranslationDAO() {
    }


    @Override
    public void setSupportedLanguages(List<String> list) {
        if (list == null)
            supportedLanguages = new ArrayList<>();
        else
            supportedLanguages.addAll(list);
    }


    @Override
    public Map<String, Map<String, String>> populateLocalization() {
        Map<String, Map<String, String>> map = new HashMap<>();


        for (String tmp : supportedLanguages) {
            ResourceBundle defaultProperties = ResourceBundle.getBundle("labels", Locale.forLanguageTag(tmp));
            map.put(tmp, resourceBundleToMap(defaultProperties));
        }
        return map;

    }


    //server per convertire un resource boundle in una map
    private Map<String, String> resourceBundleToMap(ResourceBundle resourceBundle) {

        return resourceBundle.keySet().stream().collect(Collectors.toMap(k -> k, resourceBundle::getString));
    }


}
