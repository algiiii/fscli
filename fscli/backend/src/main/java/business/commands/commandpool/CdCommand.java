package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class CdCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {
        String path = arguments.getOperand(0);
        if (path.isBlank())
            return;

        fs.cd(path);
    }
}
