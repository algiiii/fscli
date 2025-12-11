package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.service.II18nService;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HelpViewFxml {

    private final II18nService i18n;

    @Inject
    public HelpViewFxml(II18nService i18n) {
        this.i18n = i18n;
    }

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

