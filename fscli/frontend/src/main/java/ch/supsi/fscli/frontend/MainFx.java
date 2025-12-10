package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.view.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFx extends Application {

    public static final String APP_TITLE = "Files System Command Line Interpreter Simulator";

    private final ControlledFxView menuBarView;
    private final ControlledFxView commandLineView;
    private final UncontrolledFxView outputAreaView;
    private final UncontrolledFxView logAreaView;
    private final IPersistenceController persistenceController;
    private final I18nService i18n;

    public MainFx() {
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.commandLineView = CommandLineViewFxml.getInstance();
        this.outputAreaView = OutputViewFxml.getInstance();
        this.logAreaView = LogViewFxml.getInstance();
        this.persistenceController = PersistenceController.getInstance();
        this.i18n = I18nService.getInstance();
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        // vertical pane to hold the menu bar and the command line
        VBox top = new VBox(
                this.menuBarView.getNode(),
                this.commandLineView.getNode()
        );

        // root pane
        BorderPane rootPane = new BorderPane();
        rootPane.setTop(top);
        rootPane.setCenter(this.outputAreaView.getNode());
        rootPane.setBottom(this.logAreaView.getNode());

        // scene
        Scene mainScene = new Scene(rootPane);

        // put the scene onto the primary stage
        primaryStage.setTitle(MainFx.APP_TITLE);
        primaryStage.setResizable(false);
        primaryStage.setScene(mainScene);

        // on close
        primaryStage.setOnCloseRequest(e -> {
            e.consume(); // Prevent default close behavior
            handleExit(primaryStage);
        });

        // show the primary stage
        primaryStage.show();
    }

    private void handleExit(Stage stage) {
        if (persistenceController.hasUnsavedChanges()) {
            Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmationAlert.setTitle(i18n.get("dialog.exit.title"));
            confirmationAlert.setHeaderText(i18n.get("dialog.exit.unsaved.header"));
            confirmationAlert.setContentText(i18n.get("dialog.exit.unsaved.content"));

            ButtonType saveAndExitButton = new ButtonType(i18n.get("dialog.exit.button.saveAndExit"));
            ButtonType exitButton = new ButtonType(i18n.get("dialog.exit.button.exitWithoutSave"));
            ButtonType cancelButton = new ButtonType(i18n.get("dialog.exit.button.cancel"), ButtonBar.ButtonData.CANCEL_CLOSE);

            confirmationAlert.getButtonTypes().setAll(saveAndExitButton, exitButton, cancelButton);

            confirmationAlert.showAndWait().ifPresent(response -> {
                if (response == saveAndExitButton) {
                    if (persistenceController.hasCurrentFile()) {
                        persistenceController.save();
                    }
                    stage.close();
                } else if (response == exitButton) {
                    stage.close();
                }
            });
        } else {
            stage.close();
        }
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

}
