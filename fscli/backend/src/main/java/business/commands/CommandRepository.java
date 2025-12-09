package business.commands;

import business.FileSystem.FSModule;
import business.commands.commandpool.*;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import exceptions.CommandNotFoundException;

import java.util.HashMap;
import java.util.Map;

@Singleton
public class CommandRepository implements ICommandRepository {

    private Injector injector;

    private final Map<String, ICommand> commands = new HashMap<>();

    @Inject
    public CommandRepository(
            CdCommand cd,
            ClearCommand clear,
            HelpCommand help,
            LnCommand ln,
            LsCommand ls,
            MvCommand mv,
            PwdCommand pwd,
            RmCommand rm,
            RmdirCommand rmdir,
            TouchCommand touch,
            MkdirCommand mkdir
    ) {
        commands.put("cd", cd);
        commands.put("clear", clear);
        commands.put("help", help);
        commands.put("ln", ln);
        commands.put("ls", ls);
        commands.put("mv", mv);
        commands.put("pwd", pwd);
        commands.put("rm", rm);
        commands.put("rmdir", rmdir);
        commands.put("touch", touch);
        commands.put("mkdir", mkdir);
    }

    public boolean addCommand(String key, ICommand command) {
        if (commands.containsKey(key)) {
            return false;
        }

        commands.put(key, command);
        return true;
    }

    public boolean removeCommand(String key) {
        return commands.remove(key) != null;
    }

    public ICommand getCommand(String key) throws CommandNotFoundException {
        ICommand result = commands.get(key);
        if (result == null)
            throw new CommandNotFoundException();
        return result;
    }

    @Override
    public boolean hasCommand(String command) {
        return commands.containsKey(command);
    }
}
