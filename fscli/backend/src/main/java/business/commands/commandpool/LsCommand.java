package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

public class LsCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {
        StringBuilder finalString = new StringBuilder();
        for (String c : arguments.getOperands())
            finalString.append(finalString).append(fs.ls(c));


        return finalString.toString();
    }
}
