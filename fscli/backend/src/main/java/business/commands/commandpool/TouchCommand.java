package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class TouchCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.touch(c);
        }

        return "";
    }

    @Override
    public String getHelp() {
        return "touch <path>: Crea un nuovo file vuoto se non esiste.\n" +
                "Se il file esiste già, non ne modifica il contenuto.";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (!arguments.emptyFlags())
            throw new InvalidCommandArgumentException("touch: no options");
        if (arguments.operandSize() == 0)
            throw new InvalidCommandArgumentException("touch: missing argument: touch <file>");

    }
}
