package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class HelpCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        return "";
    }

    @Override
    public String getHelp() {
        return "";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (arguments.operandSize() != 0) {
            throw new InvalidCommandArgumentException("help:  has no options ");
        }
//        if (arguments.getOperands().size() > 1) {
//            throw new InvalidCommandArgumentException("help: troppi argomenti. Uso: help [comando]");
//        }
    }
}
