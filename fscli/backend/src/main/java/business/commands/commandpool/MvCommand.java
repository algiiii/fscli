package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;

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
}
