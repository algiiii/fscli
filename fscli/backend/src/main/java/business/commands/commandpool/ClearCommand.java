package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class ClearCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        return "clear";
    }

    @Override
    public String getHelp() {
        return "";
    }
}
