package ch.supsi.fscli.frontend.controller;

import business.FileSystem.commands.AbstractCommand;
import ch.supsi.fscli.frontend.model.commandLine.ErrorModel;
import ch.supsi.fscli.frontend.model.commandLine.IModelError;
import com.google.inject.AbstractModule;

public class FrontEndModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(IModelError.class).to(ErrorModel.class);
    }
}
