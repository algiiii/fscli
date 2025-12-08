package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;

import java.util.List;

public class RmdirCommand extends ICommand {


    @Override
    void execute(CommandArguments arguments) {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.rmdir(c);
        }
    }
}
