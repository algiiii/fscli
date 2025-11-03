package ch.supsi.fscli.frontend.controller;

import ch.supsi.fscli.frontend.model.commandLine.CommandLineModel;
import ch.supsi.fscli.frontend.model.commandLine.ICommandLineModel;
import ch.supsi.fscli.frontend.view.CommandLineViewFxml;
import javafx.fxml.FXML;

public class CommandLineController implements ICommandLineController {
    private static CommandLineController myself;

    ICommandLineModel model;

    protected CommandLineController() {

    }

    public static CommandLineController getInstance() {
        if (myself == null) {
            myself = new CommandLineController();
            myself.initialize();
        }
        return myself;
    }

    public void initialize() {
        model = CommandLineModel.getInstance();
    }

    @FXML
    public void enterPressed() {
        //TODO metodo chiamato dal bottone in FXML
        System.err.println("PREMUTO ENTER");
    }
}
