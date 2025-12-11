package ch.supsi.fscli.frontend.controller;

import business.FileSystem.commands.AbstractCommand;
import ch.supsi.fscli.frontend.controller.commandLine.CommandLineController;
import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.model.I18n.ISupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.I18n.SupportedLanguagesModel;
import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ErrorModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.IModelError;
import ch.supsi.fscli.frontend.model.preferences.IPreferencesModel;
import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;
import com.google.inject.AbstractModule;

public class FrontEndModule extends AbstractModule {
    @Override
    protected void configure() {

        //model Error
        bind(IModelError.class).to(ErrorModel.class);
        //CommandLine
        bind(ICommandLineModel.class).to(CommandLineModel.class);
        bind(ICommandLineController.class).to(CommandLineController.class);

        //supported languages
        bind(ISupportedLanguagesModel.class).to(SupportedLanguagesModel.class);

        //preferences
        bind(IPreferencesModel.class).to(PreferencesModel.class);

    }
}
