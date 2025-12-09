package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class RmdirCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {
        for (String c : arguments.getOperands()) {
            if (c != null)
                fs.rmdir(c);
        }
    }
}
