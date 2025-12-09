package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.view.*;
import com.google.inject.Inject;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFx extends Application {

    public static final String APP_TITLE = "Files System Command Line Interpreter Simulator";

    @Inject
    private MenuBarViewFxml menuBarView;
    @Inject
    private CommandLineViewFxml commandLineView;
    @Inject
    private OutputViewFxml outputAreaView;
    @Inject
    private LogViewFxml logAreaView;
    @Inject
    private I18nService i18n;

    public MainFx() {
        InjectorProvider.getInjector().injectMembers(this);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox top = new VBox(
                this.menuBarView.getNode(),
                this.commandLineView.getNode()
        );

        BorderPane rootPane = new BorderPane();
        rootPane.setTop(top);
        rootPane.setCenter(this.outputAreaView.getNode());
        rootPane.setBottom(this.logAreaView.getNode());

        Scene mainScene = new Scene(rootPane);

        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(mainScene);

        primaryStage.setOnCloseRequest(e -> {
            e.consume();
            handleExit(primaryStage);
        });

        primaryStage.show();
    }

    private void handleExit(Stage stage) {
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle(i18n.get("dialog.exit.title"));
        confirmationAlert.setHeaderText(i18n.get("dialog.exit.header"));
        confirmationAlert.setContentText(i18n.get("dialog.exit.content"));

        ButtonType exitButton = new ButtonType(i18n.get("dialog.exit.button.exit"));
        ButtonType cancelButton = new ButtonType(i18n.get("dialog.exit.button.cancel"), ButtonBar.ButtonData.CANCEL_CLOSE);

        confirmationAlert.getButtonTypes().setAll(exitButton, cancelButton);

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == exitButton) {
                stage.close();
            }
        });
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
