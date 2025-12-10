package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.preferences.IPreferencesController;
import ch.supsi.fscli.frontend.controller.preferences.PreferencesController;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.service.ILogService;
import ch.supsi.fscli.frontend.service.LogObserver;
import ch.supsi.fscli.frontend.service.LogService;
import ch.supsi.fscli.frontend.util.PreferenceParser;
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

public class LogViewFxml implements UncontrolledFxView, UpdatableFxView, PreferenceParser, LogObserver {
    private static LogViewFxml myself;

    private final IPreferencesController preferencesController = PreferencesController.getInstance();
    private final ILogService logService = LogService.getInstance();
    private final II18nService i18n = I18nService.getInstance();

    private static final int PREF_INSETS_SIZE = 7;
    private static final int PREF_LOG_VIEW_ROW_COUNT = 5;

    @FXML
    private ScrollPane scrollPaneForLog;

    @FXML
    private TextArea logArea;

    public static LogViewFxml getInstance() {
        if (myself == null) {
            myself = new LogViewFxml();

            try {
                URL fxmlUrl = OutputViewFxml.class.getResource("/log.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return myself;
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
