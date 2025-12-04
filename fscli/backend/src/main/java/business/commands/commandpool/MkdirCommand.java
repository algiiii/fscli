package business.commands.commandpool;

import business.FileSystem.FileSystem;
import com.google.inject.Inject;

import java.util.List;

public class MkdirCommand extends ICommand {
    @Inject
    public MkdirCommand(FileSystem fs) {
        super(fs);
    }

    @Override
    public void execute(List<String> args) {
        //pseudo-code for now


        //for now, we have to build our string with path + name

        for (String newDir : args) {
            fs.createDirectory(newDir);
        }
    }
}
