package ch.supsi.fscli.frontend.model.I18n;

import java.util.List;
import java.util.Map;

//TODO implementare get(string,string)  -> in modo da poterlo usare per cambiare lingua
public interface TranslationModelInterface {
    String getTranslation(String language, String key);

}
