package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.LogObserver;
import ch.supsi.fscli.frontend.service.LogService;
import ch.supsi.fscli.frontend.util.PreferenceParser;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.text.Font;

import java.io.IOException;
import java.net.URL;

@Singleton
public class LogViewFxml implements UncontrolledFxView, UpdatableFxView, PreferenceParser, LogObserver {

    private final IPreferencesController preferencesController;
    private final LogService logService;
    private final I18nService i18n;

    private static final int PREF_INSETS_SIZE = 7;
    private static final int PREF_LOG_VIEW_ROW_COUNT = 5;

    @FXML
    private ScrollPane scrollPaneForLog;

    @FXML
    private TextArea logArea;

    @Inject
    public LogViewFxml(IPreferencesController preferencesController, LogService logService, I18nService i18n) {
        this.preferencesController = preferencesController;
        this.logService = logService;
        this.i18n = i18n;
        loadFxml();
    }

    private void loadFxml() {
        try {
            URL fxmlUrl = LogViewFxml.class.getResource("/log.fxml");
            if (fxmlUrl != null) {
                FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                fxmlLoader.setController(this);
                fxmlLoader.load();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize() {
        this.logArea.setFont(parseFont(preferencesController.getPreference("logArea-font"), Font.font("Arial")));
        this.logArea.setPrefRowCount(parseInt(preferencesController.getPreference("logArea-visibleLines-num"), PREF_LOG_VIEW_ROW_COUNT));
        this.logArea.setEditable(false);

        this.scrollPaneForLog.setFitToHeight(false);
        this.scrollPaneForLog.setFitToWidth(true);
        this.scrollPaneForLog.setPadding(new Insets(PREF_INSETS_SIZE));
        this.scrollPaneForLog.setContent(this.logArea);

        logService.addObserver(this);
        logService.log(i18n.get("log.appStarted"));
    }

    @Override
    public void onLogMessage(String message) {
        Platform.runLater(() -> {
            logArea.appendText(message + "\n");
            logArea.setScrollTop(Double.MAX_VALUE);
        });
    }

    @Override
    public Node getNode() {
        return this.scrollPaneForLog;
    }

    @Override
    public void update() {
    }
}
