package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class MvCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        String source = arguments.getOperand(0);
        String dest = arguments.getOperand(1);
        if (source.isBlank() || dest.isBlank())
            return "";

        fs.mv(source, dest);
        return "";
    }

    @Override
    public String getHelp() {
        return "mv <source> <dest>: Sposta o rinomina file e directory.\n" +
                "Se la destinazione è una directory esistente, il file viene spostato al suo interno.\n" +
                "Se la destinazione non esiste, il file viene rinominato.";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (!arguments.getFlags().isEmpty()) {
            throw new InvalidCommandArgumentException("mv:  no options ");
        }
        if (arguments.operandSize() != 2) {
            throw new InvalidCommandArgumentException("mv: wrong arguments number: mv <source> <dest>");
        }

    }
}
