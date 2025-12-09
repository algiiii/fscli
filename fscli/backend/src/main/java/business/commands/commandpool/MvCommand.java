package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class MvCommand extends ICommand {

    @Override
    public void execute(CommandArguments arguments) {
        String source = arguments.getOperand(0);
        String dest = arguments.getOperand(1);
        if (source.isBlank() || dest.isBlank())
            return;

        fs.mv(source, dest);
    }
}
