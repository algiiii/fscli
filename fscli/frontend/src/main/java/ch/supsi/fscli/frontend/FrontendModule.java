package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.IApplicationInfoController;
import ch.supsi.fscli.frontend.controller.commandLine.CommandLineController;
import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.model.persistence.IPersistenceModel;
import ch.supsi.fscli.frontend.model.persistence.PersistenceModel;
import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.service.ILogService;
import ch.supsi.fscli.frontend.service.LogService;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Frontend DI configuration aligned with the reference project style.
 */
public class FrontendModule extends AbstractModule {
    @Override
    protected void configure() {
        // services
        bind(ILogService.class).to(LogService.class).in(Singleton.class);
        bind(II18nService.class).to(I18nService.class).in(Singleton.class);

        // controllers
        bind(IPreferencesController.class).to(PreferencesController.class).in(Singleton.class);
        bind(IPersistenceController.class).to(PersistenceController.class).in(Singleton.class);
        bind(ICommandLineController.class).to(CommandLineController.class).in(Singleton.class);
        bind(IApplicationInfoController.class).to(ApplicationInfoController.class).in(Singleton.class);

        // models
        bind(IPreferencesModel.class).to(PreferencesModel.class).in(Singleton.class);
        bind(IPersistenceModel.class).to(PersistenceModel.class).in(Singleton.class);
        bind(ICommandLineModel.class).to(CommandLineModel.class).in(Singleton.class);
    }
}
