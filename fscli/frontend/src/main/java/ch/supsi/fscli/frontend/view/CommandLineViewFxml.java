package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.commandLine.ICommandLineController;
import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.service.CommandInputObserver;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.util.PreferenceParser;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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

@Singleton
public class CommandLineViewFxml implements ControlledFxView, PreferenceParser, CommandInputObserver {

    private static final int PREF_COMMAND_SPACER_WIDTH = 11;
    private static final int COMMAND_LINE_PREF_COLUMN_COUNT = 72;
    private static final int PREF_INSETS_SIZE = 7;

    private final IPreferencesController preferencesController;
    private final ICommandLineController commandLineController;
    private final II18nService i18n;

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
    public CommandLineViewFxml(IPreferencesController preferencesController,
                               ICommandLineController commandLineController,
                               II18nService i18n) {
        this.preferencesController = preferencesController;
        this.commandLineController = commandLineController;
        this.i18n = i18n;

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(CommandLineViewFxml.class.getResource("/commandLine.fxml"));
            fxmlLoader.setController(this);
            fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize() {
        this.HBox_cli.setAlignment(Pos.BASELINE_LEFT);
        this.HBox_cli.setPadding(new Insets(PREF_INSETS_SIZE));
        this.commandLineLabel.setText(i18n.get("commandLine.label"));
        this.commandLine.setFont(parseFont(preferencesController.getPreference("cmdLine-font"), Font.font("Arial")));
        this.enterButton.setText(i18n.get("commandLine.button"));
        this.spacer1.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);
        this.spacer2.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);

        this.commandLine.setPrefColumnCount(parseInt(preferencesController.getPreference("cmdLine-columns-num"), COMMAND_LINE_PREF_COLUMN_COUNT));
        this.commandLine.setOnAction(event -> enterPressed());

        // Observer pattern: Initially disable enter button since text field is empty
        this.enterButton.setDisable(true);
        
        // Add text change listener to observe input changes
        this.commandLine.textProperty().addListener((observable, oldValue, newValue) -> {
            boolean hasText = newValue != null && !newValue.trim().isEmpty();
            onCommandInputChanged(hasText);
        });
    }

    @FXML
    public void enterPressed() {
        //TODO comportamento
        commandLineController.sendCommand(commandLine.getText());

        //empty the textbox
        this.commandLine.setText("");
    }

    @Override
    public Node getNode() {
        return this.HBox_cli;
    }

    @Override
    public void onCommandInputChanged(boolean hasText) {
        // Observer pattern callback: enable/disable Enter button based on text presence
        this.enterButton.setDisable(!hasText);
    }
}
