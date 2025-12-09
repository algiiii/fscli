package ch.supsi.fscli.frontend.controller.commandLine;

import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;

@Singleton
public class CommandLineController implements ICommandLineController {

    private final ICommandLineModel model;

    @Inject
    public CommandLineController(ICommandLineModel model) {
        this.model = model;
    }

    @Override
    public void sendCommand(String entireCommand) {
        model.sendCommand(entireCommand);
    }
}
