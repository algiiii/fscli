package ch.supsi.fscli.frontend.controller.I18n;

import ch.supsi.fscli.frontend.model.I18n.ITranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class TranslationController implements ITranslationController {
    private final ITranslationModel model;

    @Inject
    public TranslationController(ITranslationModel model) {
        this.model = model;
    }

    @Override
    public void readTranslations() {
    }
}
