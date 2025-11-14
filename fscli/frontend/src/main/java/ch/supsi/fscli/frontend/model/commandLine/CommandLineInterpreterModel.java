package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.CommandLineInterpreterApplicationInterface;

public class CommandLineInterpreterModel {
    public static CommandLineInterpreterModel myself;

    private CommandLineInterpreterApplicationInterface interpreterInterface;

    public static CommandLineInterpreterModel getInstance() {
        if (myself == null) {
            myself = new CommandLineInterpreterModel();
        }
        return myself;
    }

    private CommandLineInterpreterModel() {
    }

    public void parse(String command) {
        interpreterInterface.parse(command);
    }
}
