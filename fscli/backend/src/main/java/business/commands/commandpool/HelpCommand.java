package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class HelpCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        return "";
    }

    @Override
    public String getHelp() {
        return "";
    }
}
