package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.controller.IApplicationInfoController;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import ch.supsi.fscli.frontend.service.II18nService;
import ch.supsi.fscli.frontend.service.ILogService;
import ch.supsi.fscli.frontend.service.PersistenceObserver;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

@Singleton
public class MenuBarViewFxml implements ControlledFxView, PersistenceObserver {
    private final IPersistenceController persistenceController;
    private final ILogService logService;
    private final II18nService i18n;
    private final IApplicationInfoController appInfoController;
    private final Injector injector;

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

    @Inject
    public MenuBarViewFxml(IPersistenceController persistenceController,
                           ILogService logService,
                           II18nService i18n,
                           IApplicationInfoController appInfoController,
                           Injector injector) {
        this.persistenceController = persistenceController;
        this.logService = logService;
        this.i18n = i18n;
        this.appInfoController = appInfoController;
        this.injector = injector;

        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MenuBarViewFxml.class.getResource("/menubar.fxml"));
            fxmlLoader.setController(this);
            fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void initialize() {
        applyTranslations();
        this.createBehaviour();
        // Register as observer for persistence state changes (Observer Pattern)
        persistenceController.addObserver(this);
    }

    // Observer Pattern: called when persistence state changes
    @Override
    public void onPersistenceStateChanged(boolean hasUnsavedChanges, boolean hasCurrentFile) {
        Platform.runLater(() -> {

            this.saveMenuItem.setDisable(!hasUnsavedChanges || !hasCurrentFile);
        });
    }

    private void applyTranslations() {
        fileMenu.setText(i18n.get("menu.file"));
        newMenuItem.setText(i18n.get("menu.file.new"));
        openMenuItem.setText(i18n.get("menu.file.open"));
        saveMenuItem.setText(i18n.get("menu.file.save"));
        saveAsMenuItem.setText(i18n.get("menu.file.saveAs"));
        quitMenuItem.setText(i18n.get("menu.file.quit"));

        editMenu.setText(i18n.get("menu.edit"));
        preferencesMenuItem.setText(i18n.get("menu.edit.preferences"));

        helpMenu.setText(i18n.get("menu.help"));
        aboutMenuItem.setText(i18n.get("menu.help.about"));
        helpMenuItem.setText(i18n.get("menu.help.help"));
    }

    private void createBehaviour() {
        this.newMenuItem.setOnAction(event -> handleNew());

        this.openMenuItem.setOnAction(event -> handleOpen());

        this.saveMenuItem.setOnAction(event -> handleSave());

        this.saveAsMenuItem.setOnAction(event -> handleSaveAs());

        // Initial state: Save disabled (no unsaved changes at startup)
        this.saveMenuItem.setDisable(true);
        this.saveAsMenuItem.setDisable(false);

        this.quitMenuItem.setOnAction(event -> handleExit());

        this.preferencesMenuItem.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/preferences.fxml"));
                loader.setControllerFactory(injector::getInstance);
                Stage stage = new Stage();
                stage.setScene(new Scene(loader.load()));
                stage.setTitle(i18n.get("preferences.title"));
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
            loader.setControllerFactory(injector::getInstance);
            Stage helpStage = new Stage();
            helpStage.setTitle(i18n.get("help.title"));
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
        Alert aboutAlert = new Alert(Alert.AlertType.INFORMATION);
        aboutAlert.setTitle(i18n.get("dialog.about.title"));
        aboutAlert.setHeaderText(appInfoController.getApplicationName());

        String content = i18n.get("dialog.about.version", appInfoController.getVersion()) + "\n\n" +
                i18n.get("dialog.about.buildDate", appInfoController.getBuildTimestamp()) + "\n\n" +
                i18n.get("dialog.about.developers", appInfoController.getDevelopersString());

        aboutAlert.setContentText(content);
        aboutAlert.getButtonTypes().setAll(ButtonType.CLOSE);
        aboutAlert.showAndWait();
    }

    private void handleNew() {
        if (persistenceController.hasUnsavedChanges()) {
            Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmationAlert.setTitle(i18n.get("dialog.new.unsaved.title"));
            confirmationAlert.setHeaderText(i18n.get("dialog.new.unsaved.header"));
            confirmationAlert.setContentText(i18n.get("dialog.new.unsaved.content"));

            ButtonType saveFirstButton = new ButtonType(i18n.get("dialog.open.unsaved.button.saveFirst"));
            ButtonType continueButton = new ButtonType(i18n.get("dialog.open.unsaved.button.continue"));
            ButtonType cancelButton = new ButtonType(i18n.get("dialog.exit.button.cancel"), ButtonBar.ButtonData.CANCEL_CLOSE);

            confirmationAlert.getButtonTypes().setAll(saveFirstButton, continueButton, cancelButton);

            var result = confirmationAlert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == saveFirstButton) {
                    if (persistenceController.hasCurrentFile()) {
                        persistenceController.save();
                    } else {
                        handleSaveAs();
                    }
                } else if (result.get() == cancelButton) {
                    return;
                }
            } else {
                return;
            }
        }

        persistenceController.createNew();
        logService.log(i18n.get("log.newFilesystem"));
        // Save state updated automatically via Observer Pattern
    }

    private void handleExit() {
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
                    } else {
                        handleSaveAs();
                    }
                    Stage stage = (Stage) menuBar.getScene().getWindow();
                    stage.close();
                } else if (response == exitButton) {
                    Stage stage = (Stage) menuBar.getScene().getWindow();
                    stage.close();
                }
            });
        } else {
            Stage stage = (Stage) menuBar.getScene().getWindow();
            stage.close();
        }
    }

    private void handleOpen() {
        if (persistenceController.hasUnsavedChanges()) {
            Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
            confirmationAlert.setTitle(i18n.get("dialog.open.unsaved.title"));
            confirmationAlert.setHeaderText(i18n.get("dialog.open.unsaved.header"));
            confirmationAlert.setContentText(i18n.get("dialog.open.unsaved.content"));

            ButtonType saveFirstButton = new ButtonType(i18n.get("dialog.open.unsaved.button.saveFirst"));
            ButtonType continueButton = new ButtonType(i18n.get("dialog.open.unsaved.button.continue"));
            ButtonType cancelButton = new ButtonType(i18n.get("dialog.exit.button.cancel"), ButtonBar.ButtonData.CANCEL_CLOSE);

            confirmationAlert.getButtonTypes().setAll(saveFirstButton, continueButton, cancelButton);

            var result = confirmationAlert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == saveFirstButton) {
                    if (persistenceController.hasCurrentFile()) {
                        persistenceController.save();
                    } else {
                        handleSaveAs();
                    }
                } else if (result.get() == cancelButton) {
                    return;
                }
            } else {
                return;
            }
        }

        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(i18n.get("dialog.open.title"));
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("JSON Files", "*.json"),
                new FileChooser.ExtensionFilter("All Files", "*.*")
        );

        Stage stage = (Stage) menuBar.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            boolean success = persistenceController.loadFromFile(file);
            if (success) {
                logService.log(i18n.get("log.fileLoaded", file.getName()));
                showInfoAlert(i18n.get("dialog.open.success.title"), i18n.get("dialog.open.success.message", file.getAbsolutePath()));
                // Save state updated automatically via Observer Pattern
            } else {
                logService.log(i18n.get("log.fileLoadFailed", file.getName()));
                showErrorAlert(i18n.get("dialog.open.error.title"), i18n.get("dialog.open.error.message"));
            }
        }
    }

    private void handleSave() {
        if (persistenceController.hasCurrentFile()) {
            boolean success = persistenceController.save();
            if (success) {
                logService.log(i18n.get("log.fileSaved", persistenceController.getCurrentFile().getName()));
                showInfoAlert(i18n.get("dialog.save.success.title"), i18n.get("dialog.save.success.message", persistenceController.getCurrentFile().getAbsolutePath()));
            } else {
                logService.log(i18n.get("log.fileSaveFailed"));
                showErrorAlert(i18n.get("dialog.save.error.title"), i18n.get("dialog.save.error.message"));
            }
        } else {
            handleSaveAs();
        }
    }

    private void handleSaveAs() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(i18n.get("dialog.save.title"));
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
                logService.log(i18n.get("log.fileSaved", file.getName()));
                showInfoAlert(i18n.get("dialog.save.success.title"), i18n.get("dialog.save.success.message", file.getAbsolutePath()));
                saveMenuItem.setDisable(false);
            } else {
                logService.log(i18n.get("log.fileSaveFailed"));
                showErrorAlert(i18n.get("dialog.save.error.title"), i18n.get("dialog.save.error.message"));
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
