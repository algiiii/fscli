package business.commands.commandpool;

import business.fileSystemStructure.FileSystem;

import java.util.List;

public abstract class ICommand {

    //placing FS in common part between commands
    FileSystem fs = new FileSystem();

    /**
     * Method in common with every file system command
     *
     * @param args: list of additional options sent via command line.
     */
    public abstract void execute(List<String> args);
}
