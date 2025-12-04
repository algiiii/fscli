package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class ClearCommand extends ICommand {
    @Inject
    public ClearCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {

    }
}
