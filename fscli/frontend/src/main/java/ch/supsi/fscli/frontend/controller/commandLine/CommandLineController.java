package ch.supsi.fscli.frontend.controller.commandLine;

import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;

@Singleton
public class CommandLineController implements ICommandLineController {
    private final ICommandLineModel model;

    @Inject
    public CommandLineController(ICommandLineModel model) {
        this.model = model;
    }

    @FXML
    public void sendCommand(String entireCommand) {
        //TODO metodo chiamato dal bottone in FXML
        //needs to be send to the backend to be tokenized
        model.sendCommand(entireCommand);
    }
}
