package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class CdCommand extends ICommand {

    @Inject
    public CdCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {
        fs.cd(args.get(0));
    }
}
