package ch.supsi.fscli.frontend.model.I18n;

import application.I18n.SupportedLanguagesApplication;
import application.I18n.SupportedLanguagesApplicationInterface;
import business.I18n.SupportedLanguagesBusiness;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

//Funziona
public class SupportedLanguagesModel implements SupportedLanguagesModelInterface {

    private final String supportedLanguagesPath = "/supported-languages.properties";
    private static SupportedLanguagesModel mySelf;
    private SupportedLanguagesApplicationInterface backEnd;


    public static SupportedLanguagesModel getInstance() {
        if (mySelf == null) {
            mySelf = new SupportedLanguagesModel();
            mySelf.initialize();
        }

        return mySelf;
    }

    private void initialize() {
        backEnd = SupportedLanguagesApplication.getInstance();

    }

    //passa la lingue supportate al backend
    private void giveSupportedLanguages() {
        backEnd.updateSupportedLanguages(readSupportedLanguages());
    }

    //legge le lingue supportate e le setta nella lista che ho nel model, faccio cosi perchè potrebbe servirmi per il front-end sapere le lingue, quindi non serve salvarle nel back-end.
    // se volessi toglierle dal model , o salvarle in modo diverso posso farlo semplicmente facendo in modo che questa funzione non salvi sulla lista del model ma returni una lista.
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

    //traduce un elemento properties in una lista di string
    private List<String> translatePropertiesIntoList(Properties properties) {
        List<String> tmp = new ArrayList<>();
        for (Object key : properties.keySet()) {
            tmp.add(properties.getProperty((String) key));
        }
        return tmp;

    }


    //legge dal back-end le lingue supportate che vengono passate
    @Override
    public List<String> getSupportedLanguages() {
        giveSupportedLanguages();
        return backEnd.getSupportedLanguages();
    }
}
