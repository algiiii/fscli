package business.commands.commandpool;

import business.fileSystemStructure.FileSystem;

import java.util.List;

public interface ICommand {

    //placing FS in common part between commands
    FileSystem fs = FileSystem.getInstance();

    /**
     * Method in common with every file system command
     *
     * @param args: list of additional options sent via command line.
     */
    void execute(List<String> args);
}
