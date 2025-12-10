package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class PwdCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) throws FSException {
        fs.pwd();
    }
}
