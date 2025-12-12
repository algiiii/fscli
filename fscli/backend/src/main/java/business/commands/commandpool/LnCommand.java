package business.commands.commandpool;

import business.commands.CommandArguments;
import com.google.inject.Singleton;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

@Singleton
public class LnCommand extends ICommand {


    @Override
    public String execute(CommandArguments arguments) throws FSException {

        String source = arguments.getOperand(0);
        String target = arguments.getOperand(1);
        if (arguments.hasFlag('s'))
            fs.createSoftLink(source, target);
        else
            fs.createHardLink(source, target);
        return "";
    }

    @Override
    public String getHelp() {
        return "ln [-s] <source> <dest>: Crea un collegamento (link) a un file esistente.\n" +
                "Opzioni:\n" +
                "  (default): Crea un Hard Link.\n" +
                "  -s       : Crea un Soft Link (link simbolico).";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        for (char flag : arguments.getFlags()) {
            if (flag != 's') {
                throw new InvalidCommandArgumentException("ln: not valid option -'" + flag + "'");
            }
        }
        if (arguments.getOperands().size() != 2) {
            throw new InvalidCommandArgumentException("ln: missing arguments:  ln [-s] <source> <dest>");
        }
        if (arguments.getOperand(0).isBlank() || arguments.getOperand(1).isBlank()) {
            throw new InvalidCommandArgumentException("ln: <source> or  <dest> empty");
        }

    }

}
