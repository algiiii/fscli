package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.CommandLineInterpreterApplicationInterface;
import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;

public class CommandLineModel implements ICommandLineModel {

    private Injector injector;

    @Inject
    private final CommandLineInterpreterApplicationInterface commandLineApplication;

    //TODO
    public CommandLineModel() {
        injector = Guice.createInjector(new FSModule());
        commandLineApplication = injector.getInstance(CommandLineInterpreterApplicationInterface.class);
    }

    private void initialize() {
        //da valutare se mettere qui i comandi disponibili passando una mappa
        //pro: è nel front, quindi relativo all'applicazione
        //contro: tutta l'implementazione dei comandi deve rimanere in front
    }

    @Override
    public void sendCommand(String entireCommand) {
        commandLineApplication.execute(entireCommand);
    }
}
