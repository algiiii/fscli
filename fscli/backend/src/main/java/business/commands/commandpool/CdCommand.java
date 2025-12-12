package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class CdCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        String path = arguments.getOperand(0);
        if (path.isBlank())
            return "";

        fs.cd(path);
        return "";
    }

    @Override
    public String getHelp() {
        return "cd <path>: Cambia la directory di lavoro corrente (CWD) nel percorso specificato.\n" +
                "Supporta percorsi assoluti (es. /home) e relativi (es. .. o folder).";
    }
}
