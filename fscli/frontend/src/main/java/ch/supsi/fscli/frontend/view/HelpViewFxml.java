package ch.supsi.fscli.frontend.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HelpViewFxml {

    @FXML
    private Button closeButton;

    @FXML
    public void initialize() {
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}

