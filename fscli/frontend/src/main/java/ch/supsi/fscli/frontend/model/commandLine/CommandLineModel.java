package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.CommandLineInterpreterApplicationInterface;

public class CommandLineModel implements ICommandLineModel {

    private static CommandLineModel mySelf;

    private final CommandLineInterpreterApplicationInterface commandLineApplication = CommandLineInterpreterApplicationInterface.getInstance();

    public static CommandLineModel getInstance() {
        if (mySelf == null) {
            mySelf = new CommandLineModel();
            mySelf.initialize();
        }
        return mySelf;
    }

    private void initialize() {
        //da valutare se mettere qui i comandi disponibili passando una mappa
        //pro: è nel front, quindi relativo all'applicazione
        //contro: tutta l'implementazione dei comandi deve rimanere in front
    }

    @Override
    public void sendCommand(String entireCommand) {
        commandLineApplication.parse(entireCommand);
    }
}
