package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.model.commandLine.IOutputModel;
import ch.supsi.fscli.frontend.util.PreferenceParser;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.text.Font;

import java.io.IOException;

@Singleton
public class OutputViewFxml implements UncontrolledFxView, UpdatableFxView, PreferenceParser {

    private final IPreferencesController preferencesController;
    private final IOutputModel outputModel;
    private static final int PREF_INSETS_SIZE = 7;
    private static final int PREF_OUTPUT_VIEW_ROW_COUNT = 25;

    @FXML
    private ScrollPane scrollPaneForOutput;

    @FXML
    private TextArea outputArea;

    @Inject
    public OutputViewFxml(IPreferencesController preferencesController, IOutputModel outputModel) {
        this.preferencesController = preferencesController;
        this.outputModel = outputModel;

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(OutputViewFxml.class.getResource("/output.fxml"));
            fxmlLoader.setController(this);
            fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize() {
        this.outputArea.setFont(parseFont(preferencesController.getPreference("outArea-font"), Font.font("Arial")));


        this.outputArea.setPrefRowCount(parseInt(preferencesController.getPreference("outArea-visibleLines-num"), PREF_OUTPUT_VIEW_ROW_COUNT));
        this.outputArea.setEditable(false);

        this.scrollPaneForOutput.setFitToHeight(false);
        this.scrollPaneForOutput.setFitToWidth(true);
        this.scrollPaneForOutput.setPadding(new Insets(PREF_INSETS_SIZE));
        this.scrollPaneForOutput.setContent(this.outputArea);
        outputModel.lastOutputProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) { // Accetta anche stringhe vuote se necessario, o filtra
                appendText(newVal + "\n");
            }
        });

        outputModel.clearProperty().addListener((obs, oldVal, newVal) -> {
            this.outputArea.clear(); // Pulisce la TextArea
        });
    }

    private void appendText(String text) {
        this.outputArea.appendText(text);
    }

    @Override
    public Node getNode() {
        return this.scrollPaneForOutput;
    }

    @Override
    public void update() {
        //TODO clever things with update logic
    }
}
