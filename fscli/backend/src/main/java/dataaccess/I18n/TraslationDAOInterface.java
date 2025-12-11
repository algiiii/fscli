package dataaccess.I18n;

import com.google.inject.ImplementedBy;

import java.util.List;
import java.util.Map;

@ImplementedBy(TranslationDAO.class)
public interface TraslationDAOInterface {

    void setSupportedLanguages(List<String> list);

    Map<String, Map<String, String>> populateLocalization();

}
