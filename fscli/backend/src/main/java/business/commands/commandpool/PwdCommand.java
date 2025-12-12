package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class PwdCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        StringBuilder finalString = new StringBuilder();
        for (String c : arguments.getOperands())
            finalString.append(finalString).append(fs.pwd());
        return finalString.toString();
    }

    @Override
    public String getHelp() {
        return "pwd: Stampa a video il percorso assoluto della directory di lavoro corrente.";
    }
}
