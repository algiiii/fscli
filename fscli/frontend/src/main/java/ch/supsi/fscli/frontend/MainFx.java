package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.IPreferencesController;
import ch.supsi.fscli.frontend.controller.PreferencesController;
import ch.supsi.fscli.frontend.view.CommandLineViewFxml;
import ch.supsi.fscli.frontend.view.ControlledFxView;
import ch.supsi.fscli.frontend.view.MenuBarViewFxml;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.IOException;

public class MainFx extends Application {

    //È Sbagliato, ci deve essere l'interfaccia, così non è astratto

    //TODO per ora rimane qui, poi, allo smantellamento di MainFX va rimosso e gestito meglio
    PreferencesController preferencesController;

    private static final int PREF_INSETS_SIZE = 7;
    private static final int PREF_COMMAND_SPACER_WIDTH = 11;
    private static final int COMMAND_LINE_PREF_COLUMN_COUNT = 72;
    private static final int PREF_OUTPUT_VIEW_ROW_COUNT = 25;
    private static final int PREF_LOG_VIEW_ROW_COUNT = 5;

    private final String applicationTitle;
    private MenuBar menuBar;
    private Menu fileMenu;
    private Menu editMenu;
    private Menu helpMenu;
    private Label commandLineLabel;
    private Button enter;
    private TextField commandLine;
    private final TextArea outputView;
    private final TextArea logView;
    private Stage primaryStage;

    //TODO aggiungere real

    private final ControlledFxView menuBarView;

    private final ControlledFxView commandLineView;

    public MainFx() {
        this.applicationTitle = "filesystem command interpreter simulator";

        this.preferencesController = PreferencesController.getInstance();
        this.menuBarView = MenuBarViewFxml.getInstance();
        this.commandLineView = CommandLineViewFxml.getInstance();


        this.menuBarView.initialize();
        this.commandLineView.initialize();


        // OUTPUT VIEW (to be encapsulated properly)
        this.outputView = new TextArea();
        this.outputView.setFont(Font.font(preferencesController.getPreference("outArea-font").toString()));
        this.outputView.setId("outputView");
        this.outputView.appendText("This is an example output text...\n");

        // LOG VIEW (to be encapsulated properly)
        this.logView = new TextArea();
        this.logView.setFont(Font.font(preferencesController.getPreference("logArea-font").toString()));
        this.logView.setId("logView");
        this.logView.appendText("This is an example log text...\n");
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        
        BorderPane mainBorderPane = new BorderPane();


        // vertical pane to hold the menu bar and the command line
        VBox top = new VBox(
                this.menuBarView.getNode(),
                this.commandLineView.getNode()
        );

        mainBorderPane.setTop(top);

        // output view
        this.outputView.setPrefRowCount(PREF_OUTPUT_VIEW_ROW_COUNT);
        this.outputView.setEditable(false);

        // scroll pane to hold the output view
        ScrollPane centerPane = new ScrollPane();
        centerPane.setFitToHeight(true);
        centerPane.setFitToWidth(true);
        centerPane.setPadding(new Insets(PREF_INSETS_SIZE));
        centerPane.setContent(this.outputView);

        // log view
        this.logView.setPrefRowCount(PREF_LOG_VIEW_ROW_COUNT);
        this.logView.setEditable(false);

        // scroll pane to hold log view
        ScrollPane bottomPane = new ScrollPane();
        bottomPane.setFitToHeight(true);
        bottomPane.setFitToWidth(true);
        bottomPane.setPadding(new Insets(PREF_INSETS_SIZE));
        bottomPane.setContent(this.logView);

        // root pane
        BorderPane rootPane = new BorderPane();
        rootPane.setTop(top);
        rootPane.setCenter(centerPane);
        rootPane.setBottom(bottomPane);

        // scene
        Scene mainScene = new Scene(rootPane);

        // put the scene onto the primary stage
        primaryStage.setTitle(this.applicationTitle);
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
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Exit Application");
        confirmationAlert.setHeaderText("Are you sure you want to exit?");
        confirmationAlert.setContentText("Any unsaved changes will be lost.");

        ButtonType exitButton = new ButtonType("Exit");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

        confirmationAlert.getButtonTypes().setAll(exitButton, cancelButton);

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == exitButton) {

                //save preferences--
                System.out.println("Application is exiting...");
                stage.close();
            }
        });
    }

    public static void main(String[] args) {
        Application.launch(args);
    }

}
