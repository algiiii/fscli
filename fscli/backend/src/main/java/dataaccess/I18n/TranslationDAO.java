package dataaccess.I18n;

import java.util.*;
import java.util.stream.Collectors;

public class TranslationDAO implements TraslationDAOInterface {
    private static TranslationDAO mySelf;
    private List<String> supportedLanguages = new ArrayList<>();

    public TranslationDAO() {
    }

    public static TranslationDAO getInstance() {
        if (mySelf == null) {
            mySelf = new TranslationDAO();

        }
        return mySelf;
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
