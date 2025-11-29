package business.commands.commandpool;

import java.util.List;

public class MkdirCommand implements ICommand {
    @Override
    public void execute(List<String> args) {
        //pseudo code for now
        int startingDirectory = fs.getCurrentDirectoryInode();
        for (String newDir : args) {
            //fs.addDir(startingDirectory, newDir)
        }
    }
}
