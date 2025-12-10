package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class RmdirCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) throws FSException {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.rmdir(c);
        }
    }
}
