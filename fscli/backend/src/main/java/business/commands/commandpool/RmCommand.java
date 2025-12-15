package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class RmCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.rm(c);
        }
        return "";
    }

    @Override
    public String getHelp() {
        return "rm <path>: Rimuove (elimina) un file dal file system.\n" +
                "Attenzione: Non può rimuovere directory (usa rmdir per quelle).";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (!arguments.emptyFlags()) {
            throw new InvalidCommandArgumentException("rm: no options ");

        }
        if (arguments.operandSize() == 0)
            throw new InvalidCommandArgumentException("rm: missing arguments: rm <file>");

    }
}
