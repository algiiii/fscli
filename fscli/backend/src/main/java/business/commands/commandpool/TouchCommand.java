package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class TouchCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.touch(c);
        }
        return "";
    }
}
