package ch.supsi.fscli.frontend.controller.I18n;

import ch.supsi.fscli.frontend.model.I18n.ITranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModel;

public class TranslationController implements ITranslationController {
    private static TranslationController mySelf;
    private ITranslationModel model;


    private static TranslationController getInstance() {
        if (mySelf == null) {
            mySelf = new TranslationController();
            mySelf.initialize();
        }
        return mySelf;
    }


    private void initialize() {
        this.model = TranslationModel.getInstance();
    }

    @Override
    public void readTranslations() {
    }
}
