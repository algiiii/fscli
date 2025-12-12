package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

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
}
