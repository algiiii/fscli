package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class ClearCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        return "__CLEAR__";
    }

    @Override
    public String getHelp() {
        return "";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (arguments.operandSize() != 0 || !arguments.emptyFlags()) {
            throw new InvalidCommandArgumentException("clear: no arguments or options");
        }
    }
}
