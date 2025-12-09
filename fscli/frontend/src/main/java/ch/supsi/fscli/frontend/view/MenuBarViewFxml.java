package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.ApplicationInfoController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.controller.persistence.PersistenceController;
import ch.supsi.fscli.frontend.service.LogService;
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
    private final LogService logService = LogService.getInstance();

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
                }

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return myself;
    }

    @Override
    public void initialize() {
        this.createBehaviour();
    }

    private void createBehaviour() {
        this.openMenuItem.setOnAction(event -> handleOpen());

        this.saveMenuItem.setOnAction(event -> handleSave());

        this.saveAsMenuItem.setOnAction(event -> handleSaveAs());

        this.saveMenuItem.setDisable(false);
        this.saveAsMenuItem.setDisable(false);

        this.quitMenuItem.setOnAction(event -> handleExit());

        this.preferencesMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/preferences.fxml"));
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        this.helpMenuItem.setOnAction(event -> showHelpWindow());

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

    private void handleOpen() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Filesystem");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        Stage stage = (Stage) menuBar.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            boolean success = persistenceController.loadFromFile(file);
            if (success) {
                logService.log("Filesystem loaded from: " + file.getName());
                showInfoAlert("Open Successful", "Filesystem loaded from:\n" + file.getAbsolutePath());
            } else {
                logService.log("Failed to load filesystem from: " + file.getName());
                showErrorAlert("Open Failed", "Failed to load filesystem. The file may be corrupted or invalid.");
            }
        }
    }

    private void handleSave() {
        if (persistenceController.hasCurrentFile()) {
            boolean success = persistenceController.save();
            if (success) {
                logService.log("Filesystem saved to: " + persistenceController.getCurrentFile().getName());
                showInfoAlert("Save Successful", "Filesystem saved successfully.");
            } else {
                logService.log("Failed to save filesystem");
                showErrorAlert("Save Failed", "Failed to save filesystem. Please try again.");
            }
        } else {
            handleSaveAs();
        }
    }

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
            if (!file.getName().toLowerCase().endsWith(".json")) {
                file = new File(file.getAbsolutePath() + ".json");
            }

            boolean success = persistenceController.saveToFile(file);
            if (success) {
                logService.log("Filesystem saved to: " + file.getName());
                showInfoAlert("Save Successful", "Filesystem saved to:\n" + file.getAbsolutePath());
            } else {
                logService.log("Failed to save filesystem to: " + file.getName());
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
