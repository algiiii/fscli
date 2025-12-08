package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;

import java.util.List;

public class PwdCommand extends ICommand {


    @Override
    void execute(CommandArguments arguments) {
        fs.pwd();
    }
}
