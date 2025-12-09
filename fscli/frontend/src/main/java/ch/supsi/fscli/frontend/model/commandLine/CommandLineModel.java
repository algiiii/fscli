package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class CommandLineModel implements ICommandLineModel {

    private final InterpreterInterface commandLineApplication;

    @Inject
    public CommandLineModel(InterpreterInterface commandLineApplication) {
        this.commandLineApplication = commandLineApplication;
    }

    @Override
    public void sendCommand(String entireCommand) {
        commandLineApplication.exectuteRequest(entireCommand);
    }
}
