package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import ch.supsi.fscli.frontend.model.ApplicationContext;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class CommandLineModel implements ICommandLineModel {

    private final InterpreterInterface commandLineApplication;

    @Inject
    public CommandLineModel(InterpreterInterface interpreterInterface) {
        // Use shared ApplicationContext to ensure same FileSystem instance
        commandLineApplication = interpreterInterface;
    }

    @Override
    public void sendCommand(String entireCommand) {
        commandLineApplication.exectuteRequest(entireCommand);
    }
}
