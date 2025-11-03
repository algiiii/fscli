package ch.supsi.fscli.frontend.model.commandLine;

import ch.supsi.fscli.frontend.model.preferences.PreferencesModel;

public class CommandLineModel implements ICommandLineModel {

    private static CommandLineModel mySelf;

    //private CommandLineApplicationInterface commandLineApplication;

    public static CommandLineModel getInstance() {
        if (mySelf == null) {
            mySelf = new CommandLineModel();
            mySelf.initialize();
        }
        return mySelf;
    }

    private void initialize() {
        //TODO
    }
}
