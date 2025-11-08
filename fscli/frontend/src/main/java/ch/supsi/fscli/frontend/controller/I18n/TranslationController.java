package ch.supsi.fscli.frontend.controller.I18n;

import ch.supsi.fscli.frontend.model.I18n.TranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModelInterface;


import java.util.*;
import java.util.stream.Collectors;

public class TranslationController {
    private static TranslationController mySelf;
    private TranslationModelInterface model;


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


}
