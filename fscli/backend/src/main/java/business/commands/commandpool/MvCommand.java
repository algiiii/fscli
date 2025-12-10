package business.commands.commandpool;

import business.commands.CommandArguments;

public class MvCommand extends ICommand {

    @Override
    public void execute(CommandArguments arguments) {
        String source = arguments.getOperand(0);
        String dest = arguments.getOperand(1);
        if (source.isBlank() || dest.isBlank())
            return;

        fs.mv(source, dest);
    }
}
