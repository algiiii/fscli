package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;

public class MenuBarViewFxml implements ControlledFxView {
    private static MenuBarViewFxml myself;

    private final IPersistenceController persistenceController = PersistenceController.getInstance();

    @FXML
    private MenuBar menuBar;

    @FXML
    private Menu fileMenu;
    @FXML
    private Menu editMenu;
    @FXML
    private Menu helpMenu;

    @FXML
    private MenuItem newMenuItem;
    @FXML
    private MenuItem openMenuItem;
    @FXML
    private MenuItem saveMenuItem;
    @FXML
    private MenuItem saveAsMenuItem;
    @FXML
    private MenuItem quitMenuItem;
    @FXML
    private MenuItem preferencesMenuItem;
    @FXML
    private MenuItem aboutMenuItem;
    @FXML
    private MenuItem helpMenuItem;

    private MenuBarViewFxml() {
    }


    public static MenuBarViewFxml getInstance() {
        if (myself == null) {
            myself = new MenuBarViewFxml();

            try {
                URL fxmlUrl = MenuBarViewFxml.class.getResource("/menubar.fxml");
                if (fxmlUrl != null) {
                    FXMLLoader fxmlLoader = new FXMLLoader(fxmlUrl);
                    fxmlLoader.setController(myself);
                    fxmlLoader.load();
                    //TODO per la lingua
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize() {
        //TODO da aggiungere tutta la logica di inizializzazione


        //ultima chiamata da fare
        this.createBehaviour();
    }

    /**
     * Initializes all menu items behaviour, adding event listeners for each of them
     */
    private void createBehaviour() {
        // Save
        this.saveMenuItem.setOnAction(event -> handleSave());

        // Save As
        this.saveAsMenuItem.setOnAction(event -> handleSaveAs());

        // Enable save menu items since filesystem is always available
        this.saveMenuItem.setDisable(false);
        this.saveAsMenuItem.setDisable(false);

        // Quit/Exit
        this.quitMenuItem.setOnAction(event -> handleExit());

        // Preferences
        this.preferencesMenuItem.setOnAction(event -> {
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

        // Help
        this.helpMenuItem.setOnAction(event -> showHelpWindow());

        // About
        this.aboutMenuItem.setOnAction(event -> showAboutDialog());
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

    private void handleExit() {
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Exit Application");
        confirmationAlert.setHeaderText("Are you sure you want to exit?");
        confirmationAlert.setContentText("Any unsaved changes will be lost.");

        ButtonType exitButton = new ButtonType("Exit");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);

        confirmationAlert.getButtonTypes().setAll(exitButton, cancelButton);

        confirmationAlert.showAndWait().ifPresent(response -> {
            if (response == exitButton) {
                System.out.println("Application is exiting...");
                Stage stage = (Stage) menuBar.getScene().getWindow();
                stage.close();
            }
        });
    }

    /**
     * Handles the Save menu action.
     * If a file is already associated, saves to that file.
     * Otherwise, opens the Save As dialog.
     */
    private void handleSave() {
        if (persistenceController.hasCurrentFile()) {
            boolean success = persistenceController.save();
            if (success) {
                showInfoAlert("Save Successful", "Filesystem saved successfully.");
            } else {
                showErrorAlert("Save Failed", "Failed to save filesystem. Please try again.");
            }
        } else {
            // No current file, fall back to Save As
            handleSaveAs();
        }
    }

    /**
     * Handles the Save As menu action.
     * Opens a file chooser dialog to select the save location.
     */
    private void handleSaveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Filesystem As");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );
        fileChooser.setInitialFileName("filesystem.json");

        Stage stage = (Stage) menuBar.getScene().getWindow();
        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            // Ensure .json extension if not present
            if (!file.getName().toLowerCase().endsWith(".json")) {
                file = new File(file.getAbsolutePath() + ".json");
            }

            boolean success = persistenceController.saveToFile(file);
            if (success) {
                showInfoAlert("Save Successful", "Filesystem saved to:\n" + file.getAbsolutePath());
            } else {
                showErrorAlert("Save Failed", "Failed to save filesystem. Please try again.");
            }
        }
    }

    private void showInfoAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showErrorAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public Node getNode() {
        return this.menuBar;
    }
}
