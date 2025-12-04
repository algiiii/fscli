package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class MvCommand extends ICommand {
    @Inject
    public MvCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {

    }
}
