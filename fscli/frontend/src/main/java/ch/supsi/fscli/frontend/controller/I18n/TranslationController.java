package ch.supsi.fscli.frontend.controller.I18n;

import ch.supsi.fscli.frontend.model.I18n.TranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModelInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;


import java.util.*;
import java.util.stream.Collectors;

@Singleton
public class TranslationController implements TranslationControllerInterface {
    private final TranslationModelInterface model;

    @Inject
    public TranslationController(TranslationModelInterface model) {
        this.model = model;
    }


    @Override
    public void readTranslations() {

    }
}
