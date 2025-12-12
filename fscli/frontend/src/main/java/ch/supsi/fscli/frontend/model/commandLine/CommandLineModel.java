package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class CommandLineModel implements ICommandLineModel {

    private final InterpreterInterface commandLineApplication;
    private final IOutputModel outputModel;

    @Inject
    public CommandLineModel(InterpreterInterface interpreterInterface, IOutputModel outputModel) {
        // Use shared ApplicationContext to ensure same FileSystem instance
        commandLineApplication = interpreterInterface;
        this.outputModel = outputModel;

    }

    @Override
    public void sendCommand(String entireCommand) {


        String result = commandLineApplication.exectuteRequest(entireCommand);
        if (result != null && !result.isEmpty())
            outputModel.printResult(result);
        if (result.equals("__CLEAR__"))
            outputModel.clear();


    }
}
