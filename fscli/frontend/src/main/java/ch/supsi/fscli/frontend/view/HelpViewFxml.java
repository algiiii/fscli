package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.InjectorProvider;
import ch.supsi.fscli.frontend.service.I18nService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class HelpViewFxml {

    private I18nService i18n;

    @FXML
    private Button closeButton;

    @FXML
    public void initialize() {
        this.i18n = InjectorProvider.get(I18nService.class);
        closeButton.setText(i18n.get("help.close"));
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
