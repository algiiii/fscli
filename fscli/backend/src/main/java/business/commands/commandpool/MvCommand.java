package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;

import java.util.List;

public class MvCommand extends ICommand {

    @Override
    void execute(CommandArguments arguments) {
        String source = arguments.getOperand(0);
        String dest = arguments.getOperand(1);
        if (source.isBlank() || dest.isBlank())
            return;

        fs.mv(source, dest);
    }
}
