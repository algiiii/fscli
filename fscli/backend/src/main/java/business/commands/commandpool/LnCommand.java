package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class LnCommand extends ICommand {
    @Inject
    public LnCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {

    }
}
