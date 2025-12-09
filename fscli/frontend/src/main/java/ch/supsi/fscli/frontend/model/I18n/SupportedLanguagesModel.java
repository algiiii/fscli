package ch.supsi.fscli.frontend.model.I18n;

import application.I18n.SupportedLanguagesApplicationInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

@Singleton
public class SupportedLanguagesModel implements SupportedLanguagesModelInterface {

    private final String supportedLanguagesPath = "/supported-languages.properties";
    private final SupportedLanguagesApplicationInterface backEnd;

    @Inject
    public SupportedLanguagesModel(SupportedLanguagesApplicationInterface backEnd) {
        this.backEnd = backEnd;
    }

    private void giveSupportedLanguages() {
        backEnd.updateSupportedLanguages(readSupportedLanguages());
    }

    private List<String> readSupportedLanguages() {
        Properties tmpProperties = new Properties();
        InputStream inputStreamSupportedLanguages = this.getClass().getResourceAsStream(supportedLanguagesPath);
        try {
            tmpProperties.load(inputStreamSupportedLanguages);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return translatePropertiesIntoList(tmpProperties);
    }

    private List<String> translatePropertiesIntoList(Properties properties) {
        List<String> tmp = new ArrayList<>();
        for (Object key : properties.keySet()) {
            tmp.add(properties.getProperty((String) key));
        }
        return tmp;
    }

    @Override
    public List<String> getSupportedLanguages() {
        giveSupportedLanguages();
        return backEnd.getSupportedLanguages();
    }
}
