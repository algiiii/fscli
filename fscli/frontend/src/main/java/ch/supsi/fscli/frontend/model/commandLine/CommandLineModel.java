package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import ch.supsi.fscli.frontend.model.ApplicationContext;

public class CommandLineModel implements ICommandLineModel {

    private final InterpreterInterface commandLineApplication;

    public CommandLineModel() {
        // Use shared ApplicationContext to ensure same FileSystem instance
        commandLineApplication = ApplicationContext.getInstance().getInterpreter();
    }

    @Override
    public void sendCommand(String entireCommand) {
        commandLineApplication.exectuteRequest(entireCommand);
    }
}
