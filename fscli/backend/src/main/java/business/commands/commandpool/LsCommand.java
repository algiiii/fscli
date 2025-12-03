package business.commands.commandpool;

import java.util.List;

public class LsCommand extends ICommand {
    @Override
    public void execute(List<String> args) {
        String res = "";

        if (args.isEmpty()) {
            //no args -> ls of current directory
            res = ".";
        } else {
            //if there are -> ls of the specified path
            res = args.get(0);
        }

        List<String> content = null; //TODO capire come far esporre dal fs un metodo per elencare i file
    }
}
