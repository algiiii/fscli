package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.I18n.TranslationController;
import ch.supsi.fscli.frontend.controller.I18n.TranslationControllerInterface;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.model.I18n.TranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModelInterface;
import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        // Collega l'interfaccia alla classe concreta
        // Singleton assicura che sia la STESSA istanza per tutti i controller
        bind(ICommandLineModel.class).to(CommandLineModel.class).in(Singleton.class);

        bind(IPreferencesModel.class)
                .to(PreferencesModel.class)
                .in(Singleton.class);


        bind(TranslationModelInterface.class)
                .to(TranslationModel.class)
                .in(Singleton.class);

        bind(IPreferencesController.class)
                .to(PreferencesController.class)
                .in(Singleton.class);
        bind(TranslationControllerInterface.class)
                .to(TranslationController.class)
                .in(Singleton.class);
    }

}
