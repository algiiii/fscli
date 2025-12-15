package business.commands.commandpool;

import business.commands.CommandArguments;
import exceptions.FSException;
import exceptions.InvalidCommandArgumentException;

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

    @Override
    public String getHelp() {
        return "ls [-i] [path]: Elenca il contenuto di una directory.\n" +
                "Se il path non è specificato, usa la directory corrente.\n" +
                "Opzioni:\n" +
                "  -i : Mostra il numero di inode accanto a ogni file/directory.";

    }

    @Override
    public void validateArgs(CommandArguments arguments) throws InvalidCommandArgumentException {
        for (char flag : arguments.getFlags()) {
            if (flag != 'i') {
                throw new InvalidCommandArgumentException("ls: invalid option '" + flag + "'");
            }
        }


    }
}
