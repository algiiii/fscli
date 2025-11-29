package business.commands;

public class CommandContext {
    private String command;

    private String[] options;

    private boolean correctOptions = false;

    public CommandContext(String command, String[] options) {
        this.command = command;
        this.options = options;
    }

    public void checkCorrectOptions() {
        //all procedure to check syntax errors for the options, the command has already been checked
        
    }
}
