package business.commands.commandpool;

import business.commands.CommandArguments;

public class TouchCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.touch(c);
        }
    }
}
