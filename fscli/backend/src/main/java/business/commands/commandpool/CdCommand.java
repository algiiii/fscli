package business.commands.commandpool;

import business.commands.CommandArguments;

public class CdCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {
        String path = arguments.getOperand(0);
        if (path.isBlank())
            return;

        fs.cd(path);
    }
}
