package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class RmdirCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.rmdir(c);
        }
        return "";
    }

    @Override
    public String getHelp() {
        return "rmdir <path>: Rimuove una directory.\n" +
                "La directory deve essere vuota per poter essere eliminata.";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (!arguments.emptyFlags()) {
            throw new InvalidCommandArgumentException("rmdir: no options ");
        }
        if (arguments.operandSize() == 0)
            throw new InvalidCommandArgumentException("rmdir: missing argument: rmdir <directory>");


    }
}
