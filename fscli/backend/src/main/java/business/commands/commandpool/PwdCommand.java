package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class PwdCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {

        return fs.pwd();
    }

    @Override
    public String getHelp() {
        return "pwd: Stampa a video il percorso assoluto della directory di lavoro corrente.";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (arguments.operandSize() != 0 || !arguments.emptyFlags()) {
            throw new InvalidCommandArgumentException("pwd: no arguments or options");
        }

    }
}
