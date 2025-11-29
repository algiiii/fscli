package business.commands.commandpool;

import java.util.List;

public interface ICommand {
    /**
     * Method in common with every file system command
     *
     * @param args: list of additional options sent via command line.
     */
    void execute(List<String> args);
}
