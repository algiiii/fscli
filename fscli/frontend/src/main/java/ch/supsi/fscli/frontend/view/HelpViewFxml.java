package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.service.I18nService;
import ch.supsi.fscli.frontend.service.II18nService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HelpViewFxml {

    private final II18nService i18n = I18nService.getInstance();

    @FXML
    private Button closeButton;

    @FXML
    public void initialize() {
        closeButton.setText(i18n.get("help.close"));
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}

