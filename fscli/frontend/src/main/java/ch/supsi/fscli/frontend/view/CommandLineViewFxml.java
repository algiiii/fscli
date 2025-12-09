package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.commandLine.CommandLineController;
import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.util.PreferenceParser;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.text.Font;

import java.io.IOException;
import java.net.URL;

public class CommandLineViewFxml implements ControlledFxView, PreferenceParser {

    private static final int PREF_COMMAND_SPACER_WIDTH = 11;
    private static final int COMMAND_LINE_PREF_COLUMN_COUNT = 72;
    private static final int PREF_INSETS_SIZE = 7;

    private static CommandLineViewFxml myself;

    private final IPreferencesController preferencesController;

    private final ICommandLineController commandLineController;


    @FXML
    private HBox HBox_cli;


    @FXML
    private Label commandLineLabel;

    @FXML
    private Region spacer1;

    @FXML
    private TextField commandLine;

    @FXML
    private Region spacer2;

    @FXML
    private Button enterButton;

    @Inject
    public CommandLineViewFxml(IPreferencesController controller, ICommandLineController commandLineController) {
        this.preferencesController = controller;
        this.commandLineController = commandLineController;
    }

    public static CommandLineViewFxml getInstance() {
        if (myself == null) {

            try {
                URL fxmlUrl = CommandLineViewFxml.class.getResource("/commandLine.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    Node node = fxmlLoader.load();
                    myself = fxmlLoader.getController();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize() {
        //da aggiornare con controller per traduzioni
        this.HBox_cli.setAlignment(Pos.BASELINE_LEFT);
        this.HBox_cli.setPadding(new Insets(PREF_INSETS_SIZE));
        this.commandLineLabel.setText("Command:");
        this.commandLine.setFont(parseFont(preferencesController.getPreference("cmdLine-font"), Font.font("Arial")));
        this.enterButton.setText("Enter");
        this.spacer1.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);
        this.spacer2.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);

        this.commandLine.setPrefColumnCount(parseInt(preferencesController.getPreference("cmdLine-columns-num"), COMMAND_LINE_PREF_COLUMN_COUNT));
    }

    @FXML
    public void enterPressed() {
        //TODO comportamento
        commandLineController.sendCommand(commandLine.getText());
    }


    @Override
    public Node getNode() {
        return this.HBox_cli;
    }
}
