package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;

import java.util.List;

public class CdCommand extends ICommand {


    @Override
    void execute(CommandArguments arguments) {
        String path = arguments.getOperand(0);
        if (path.isBlank())
            return;

        fs.cd(path);
    }
}
