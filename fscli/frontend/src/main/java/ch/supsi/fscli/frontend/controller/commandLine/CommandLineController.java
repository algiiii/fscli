package ch.supsi.fscli.frontend.controller.commandLine;

import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import javafx.fxml.FXML;

public class CommandLineController implements ICommandLineController {
    private static CommandLineController myself;

    private final ICommandLineModel model = CommandLineModel.getInstance();

    protected CommandLineController() {

    }

    public static CommandLineController getInstance() {
        if (myself == null) {
            myself = new CommandLineController();
        }
        return myself;
    }

    @FXML
    public void sendCommand(String entireCommand) {
        //TODO metodo chiamato dal bottone in FXML
        //needs to be send to the backend to be tokenized
        model.sendCommand(entireCommand);
    }
}
