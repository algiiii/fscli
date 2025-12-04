package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class PwdCommand extends ICommand {

    @Inject
    public PwdCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {

    }
}
