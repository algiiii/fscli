package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

import java.util.List;

public class LsCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        StringBuilder finalString = new StringBuilder();
        List<String> targets = arguments.getOperands();
        if (targets.isEmpty()) {
            targets = List.of("");
        }

        if (arguments.hasFlag('i')) {
            for (String c : targets) {
                finalString.append(fs.lsInode(c)).append("\n");
            }
        } else {
            for (String c : targets) {
                finalString.append(fs.ls(c)).append(" ");
            }
        }

        return finalString.toString();
    }
}
