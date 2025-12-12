package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class CdCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        String path = arguments.getOperand(0);
        if (path.isBlank())
            return "";

        fs.cd(path);
        return "";
    }
}
