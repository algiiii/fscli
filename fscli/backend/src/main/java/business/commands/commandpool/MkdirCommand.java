package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class MkdirCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        if (arguments.getOperands().isEmpty())
            throw new InvalidCommandArgumentException("not enough argoumets");
        if (arguments.operandSize() == 0)
            fs.mkdir(".");

        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.mkdir(c);
        }
        return "";
    }

    @Override
    public String getHelp() {
        return "mkdir <path>: Crea una nuova directory.\n" +
                "È necessario specificare il nome della directory da creare.";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (!arguments.emptyFlags())
            throw new InvalidCommandArgumentException("mkdir: no options");
        if (arguments.operandSize() == 0)
            throw new InvalidCommandArgumentException("mkdir: missing arguments: mkidir <directory>");
    }
}
