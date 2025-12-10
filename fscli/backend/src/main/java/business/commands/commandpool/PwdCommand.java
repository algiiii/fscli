package business.commands.commandpool;

import business.commands.CommandArguments;

public class PwdCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {
        fs.pwd();
    }
}
