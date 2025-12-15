package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

public class HelpCommand extends ICommand {

    @Override
    public String execute(CommandArguments arguments) throws FSException {
        String helpMsg = """
                Comandi Disponibili:
                
                - pwd               : Mostra il percorso corrente
                - cd <path>         : Cambia directory
                - ls                : Lista contenuto
                - ls -i             : Lista contenuto (inode)
                - mkdir <nome>      : Crea directory
                - touch <nome>      : Crea file
                - mv <src> <dst>    : Sposta file/dir
                - rm <nome>         : Rimuove file
                - rmdir <nome>      : Rimuove directory
                - ln <src> <dst>    : Crea hard link
                - ln -s <src> <dst> : Crea soft link
                """;

        return helpMsg;
    }

    @Override
    public String getHelp() {
        return "";
    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        if (arguments.operandSize() != 0) {
            throw new InvalidCommandArgumentException("help:  has no options ");
        }

    }
}
