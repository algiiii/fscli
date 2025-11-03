package ch.supsi.fscli.frontend;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.IPreferencesController;
import ch.supsi.fscli.frontend.controller.PreferencesController;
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
    private final Menu fileMenu;
    private final Menu editMenu;
    private final Menu helpMenu;
    private final Label commandLineLabel;
    private final Button enter;
    private final TextField commandLine;
    private final TextArea outputView;
    private final TextArea logView;
    private Stage primaryStage;

    //TODO aggiungere real

    private final ControlledFxView menuBarView;

    public MainFx() {
        this.applicationTitle = "filesystem command interpreter simulator";

        this.preferencesController = PreferencesController.getInstance();
        this.menuBarView = MenuBarViewFxml.getInstance();


        this.menuBarView.initialize();

        // FILE MENU
        MenuItem newMenuItem = new MenuItem("New");
        newMenuItem.setId("newMenuItem");

        MenuItem openMenuItem = new MenuItem("Open...");
        openMenuItem.setId("openMenuItem");

        MenuItem saveMenuItem = new MenuItem("Save");
        saveMenuItem.setId("saveMenuItem");

        MenuItem saveAsMenuItem = new MenuItem("Save as...");
        saveAsMenuItem.setId("saveAsMenuItem");

        MenuItem exitMenuItem = new MenuItem("Exit");
        exitMenuItem.setId("exitMenuItem");
        exitMenuItem.setOnAction(event -> handleExit(primaryStage));

        this.fileMenu = new Menu("File");
        this.fileMenu.setId("fileMenu");
        this.fileMenu.getItems().add(newMenuItem);
        this.fileMenu.getItems().add(new SeparatorMenuItem());
        this.fileMenu.getItems().add(openMenuItem);
        this.fileMenu.getItems().add(saveMenuItem);
        this.fileMenu.getItems().add(saveAsMenuItem);
        this.fileMenu.getItems().add(new SeparatorMenuItem());
        this.fileMenu.getItems().add(exitMenuItem);

        // EDIT MENU
        MenuItem preferencesMenuItem = new MenuItem("Preferences...");
        preferencesMenuItem.setId("preferencesMenuItem");


        this.editMenu = new Menu("Edit");
        this.editMenu.setId("editMenu");
        this.editMenu.getItems().add(preferencesMenuItem);

        preferencesMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/preferences.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                //TODO baseline per la lingua
                //ResourceBundle bundle = getResourceBundle();
                //String title = bundle.getString("preferences.title");
                //stage.setTitle(title);
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        // HELP MENU
        MenuItem helpMenuItem = new MenuItem("Help");
        helpMenuItem.setId("helpMenuItem");
        helpMenuItem.setOnAction(event -> showHelpWindow());

        MenuItem aboutMenuItem = new MenuItem("About");
        aboutMenuItem.setId("aboutMenuItem");
        aboutMenuItem.setOnAction(event -> showAboutDialog());

        this.helpMenu = new Menu("Help");
        this.helpMenu.setId("helpMenu");
        this.helpMenu.getItems().add(helpMenuItem);
        this.helpMenu.getItems().add(aboutMenuItem);

        /*
        // MENU BAR
        this.menuBar = new MenuBar();
        this.menuBar.getMenus().addAll(fileMenu, editMenu, helpMenu);
        */

        // COMMAND LINE
        this.enter = new Button("enter");
        this.enter.setId("enter");

        this.commandLineLabel = new Label("command");
        this.commandLine = new TextField();
        this.commandLine.setFont(Font.font(preferencesController.getPreference("cmdLine-font").toString()));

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

        // command line
        this.commandLine.setPrefColumnCount(COMMAND_LINE_PREF_COLUMN_COUNT);

        BorderPane mainBorderPane = new BorderPane();
        mainBorderPane.setTop(this.menuBarView.getNode());

        // horizontal box to hold the command line
        HBox commandLinePane = new HBox();
        commandLinePane.setAlignment(Pos.BASELINE_LEFT);
        commandLinePane.setPadding(new Insets(PREF_INSETS_SIZE));

        Region spacer1 = new Region();
        spacer1.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);

        Region spacer2 = new Region();
        spacer2.setPrefWidth(PREF_COMMAND_SPACER_WIDTH);

        commandLinePane.getChildren().add(this.commandLineLabel);
        commandLinePane.getChildren().add(spacer1);
        commandLinePane.getChildren().add(this.commandLine);
        commandLinePane.getChildren().add(spacer2);
        commandLinePane.getChildren().add(this.enter);

        // vertical pane to hold the menu bar and the command line
        VBox top = new VBox(
                this.menuBarView.getNode(),
                commandLinePane
        );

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
        primaryStage.setResizable(true);
        primaryStage.setScene(mainScene);

        // on close
        primaryStage.setOnCloseRequest(e -> {
            e.consume(); // Prevent default close behavior
            handleExit(primaryStage);
        });

        // show the primary stage
        primaryStage.show();
    }

    private void showHelpWindow() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/help.fxml"));
            Stage helpStage = new Stage();
            helpStage.setTitle("Help - Filesystem Command Interpreter Simulator");
            helpStage.setScene(new Scene(loader.load()));
            helpStage.setResizable(true);
            helpStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Fallback: show a simple alert if FXML cannot be loaded
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Help");
            alert.setHeaderText("Help - Filesystem Command Interpreter Simulator");
            alert.setContentText("Error loading help window. Please check the application resources.");
            alert.showAndWait();
        }
    }

    private void showAboutDialog() {
        ApplicationInfoController appInfoController = ApplicationInfoController.getInstance();

        Alert aboutAlert = new Alert(Alert.AlertType.INFORMATION);
        aboutAlert.setTitle("About");
        aboutAlert.setHeaderText("About " + appInfoController.getApplicationName());

        String content = String.format(
                "version: %s\n\n" +
                        "build date: %s\n\n" +
                        "Developed by: %s",
                appInfoController.getVersion(),
                appInfoController.getBuildTimestamp(),
                appInfoController.getDevelopersString()
        );

        aboutAlert.setContentText(content);
        aboutAlert.getButtonTypes().setAll(ButtonType.CLOSE);
        aboutAlert.showAndWait();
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
