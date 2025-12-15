package ch.supsi.fscli.frontend.view;

import ch.supsi.fscli.frontend.service.II18nService;
import com.google.inject.Inject;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class HelpViewFxml {

    private final II18nService i18n;

    @Inject
    public HelpViewFxml(II18nService i18n) {
        this.i18n = i18n;
    }

    @FXML
    private Label titleLabel;

    @FXML
    private TextArea helpContent;

    @FXML
    private Button closeButton;

    @FXML
    public void initialize() {
        titleLabel.setText(i18n.get("help.title"));
        closeButton.setText(i18n.get("help.close"));
        helpContent.setText(buildHelpContent());
    }

    private String buildHelpContent() {
        StringBuilder sb = new StringBuilder();
        
        // Application Features
        sb.append(i18n.get("help.section.features")).append("\n");
        sb.append("─".repeat(50)).append("\n");
        sb.append("• ").append(i18n.get("help.feature.newFilesystem")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.saveAs")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.save")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.load")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.command")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.helpManual")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.credits")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.guiFeedback")).append("\n");
        sb.append("• ").append(i18n.get("help.feature.commandFeedback")).append("\n\n");
        
        // Command Interpreter Feedback
        sb.append(i18n.get("help.section.feedback")).append("\n");
        sb.append("─".repeat(50)).append("\n");
        sb.append("• ").append(i18n.get("help.feedback.success")).append("\n");
        sb.append("• ").append(i18n.get("help.feedback.notFound")).append("\n");
        sb.append("• ").append(i18n.get("help.feedback.wrongSyntax")).append("\n\n");
        
        // User Preferences
        sb.append(i18n.get("help.section.preferences")).append("\n");
        sb.append("─".repeat(50)).append("\n");
        sb.append("• ").append(i18n.get("help.pref.language")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.cmdColumns")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.outputRows")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.logRows")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.cmdFont")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.outputFont")).append("\n");
        sb.append("• ").append(i18n.get("help.pref.logFont")).append("\n\n");
        
        // Available Commands
        sb.append(i18n.get("help.section.commands")).append("\n");
        sb.append("─".repeat(50)).append("\n");
        sb.append("pwd                        ").append(i18n.get("help.cmd.pwd")).append("\n");
        sb.append("touch FILE...              ").append(i18n.get("help.cmd.touch")).append("\n");
        sb.append("mkdir DIRECTORY...         ").append(i18n.get("help.cmd.mkdir")).append("\n");
        sb.append("cd [DIRECTORY]             ").append(i18n.get("help.cmd.cd")).append("\n");
        sb.append("rm FILE...                 ").append(i18n.get("help.cmd.rm")).append("\n");
        sb.append("rmdir DIRECTORY...         ").append(i18n.get("help.cmd.rmdir")).append("\n");
        sb.append("mv SOURCE DESTINATION      ").append(i18n.get("help.cmd.mv")).append("\n");
        sb.append("ln [-s] TARGET LINK_NAME   ").append(i18n.get("help.cmd.ln")).append("\n");
        sb.append("ls [-i] [FILE]...          ").append(i18n.get("help.cmd.ls")).append("\n");
        sb.append("clear                      ").append(i18n.get("help.cmd.clear")).append("\n");
        sb.append("help                       ").append(i18n.get("help.cmd.help")).append("\n");
        
        return sb.toString();
    }

    @FXML
    private void handleClose() {
        Stage stage = (Stage) closeButton.getScene().getWindow();
        stage.close();
    }
}
