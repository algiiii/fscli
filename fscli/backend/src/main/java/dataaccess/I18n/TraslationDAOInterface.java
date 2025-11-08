package dataaccess.I18n;

import java.util.List;
import java.util.Map;

public interface TraslationDAOInterface {

    void setSupportedLanguages(List<String> list);

    Map<String, Map<String, String>> populateLocalization();

}
