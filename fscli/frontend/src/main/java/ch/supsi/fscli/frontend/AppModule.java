package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.I18n.TranslationController;
import ch.supsi.fscli.frontend.controller.I18n.TranslationControllerInterface;
import ch.supsi.fscli.frontend.controller.commandLine.CommandLineController;
import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModelInterface;
import ch.supsi.fscli.frontend.model.I18n.TranslationModel;
import ch.supsi.fscli.frontend.model.I18n.TranslationModelInterface;
import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import ch.supsi.fscli.frontend.model.persistence.PersistenceModel;
import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.LogService;
import ch.supsi.fscli.frontend.view.CommandLineViewFxml;
import ch.supsi.fscli.frontend.view.LogViewFxml;
import ch.supsi.fscli.frontend.view.MenuBarViewFxml;
import ch.supsi.fscli.frontend.view.OutputViewFxml;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

public class AppModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IPreferencesModel.class).to(PreferencesModel.class).in(Singleton.class);
        bind(IPreferencesController.class).to(PreferencesController.class).in(Singleton.class);

        bind(ICommandLineModel.class).to(CommandLineModel.class).in(Singleton.class);
        bind(ICommandLineController.class).to(CommandLineController.class).in(Singleton.class);

        bind(IPersistenceModel.class).to(PersistenceModel.class).in(Singleton.class);
        bind(IPersistenceController.class).to(PersistenceController.class).in(Singleton.class);

        bind(SupportedLanguagesModelInterface.class).to(SupportedLanguagesModel.class).in(Singleton.class);
        bind(TranslationModelInterface.class).to(TranslationModel.class).in(Singleton.class);
        bind(TranslationControllerInterface.class).to(TranslationController.class).in(Singleton.class);

        bind(I18nService.class).in(Singleton.class);
        bind(LogService.class).in(Singleton.class);
        bind(ApplicationInfoController.class).in(Singleton.class);

        bind(MenuBarViewFxml.class).in(Singleton.class);
        bind(CommandLineViewFxml.class).in(Singleton.class);
        bind(OutputViewFxml.class).in(Singleton.class);
        bind(LogViewFxml.class).in(Singleton.class);
    }
}
