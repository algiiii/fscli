package ch.supsi.fscli.frontend.controller;

import business.FileSystem.commands.AbstractCommand;
import ch.supsi.fscli.frontend.controller.commandLine.CommandLineController;
import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.model.I18n.ISupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ErrorModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.IModelError;
import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import ch.supsi.fscli.frontend.model.persistence.PersistenceModel;
import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.service.ILogService;
import ch.supsi.fscli.frontend.service.LogService;
import ch.supsi.fscli.frontend.view.CommandLineViewFxml;
import ch.supsi.fscli.frontend.view.LogViewFxml;
import ch.supsi.fscli.frontend.view.MenuBarViewFxml;
import ch.supsi.fscli.frontend.view.OutputViewFxml;
import com.google.inject.AbstractModule;

public class FrontEndModule extends AbstractModule {
    @Override
    protected void configure() {

        // Services
        bind(ILogService.class).to(LogService.class);
        bind(II18nService.class).to(I18nService.class);

        // Models
        bind(IPreferencesModel.class).to(PreferencesModel.class);
        bind(IPersistenceModel.class).to(PersistenceModel.class);
        bind(ICommandLineModel.class).to(CommandLineModel.class);

        // Controllers
        bind(IPreferencesController.class).to(PreferencesController.class);
        bind(IPersistenceController.class).to(PersistenceController.class);
        bind(ICommandLineController.class).to(CommandLineController.class);
        bind(IApplicationInfoController.class).to(ApplicationInfoController.class);

        // Views
        // È utile bindarle come Singleton per assicurarsi che JavaFX non ne crei copie se richieste più volte
        bind(MenuBarViewFxml.class);
        bind(CommandLineViewFxml.class);
        bind(OutputViewFxml.class);
        bind(LogViewFxml.class);
        // bind(PreferencesViewFxml.class).in(Singleton.class);
    
    }
}
