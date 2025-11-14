package business.commands;

import business.commands.commandpool.LsCommand;

import java.util.HashMap;
import java.util.Map;

public class CommandRepository {
    private static CommandRepository myself;

    private final Map<String, ICommand> commands;

    public static CommandRepository getInstance() {
        if (myself == null) {
            myself = new CommandRepository();
        }
        return myself;
    }

    private CommandRepository() {
        this.commands = new HashMap<>();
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

    public ICommand getCommand(String key) {
        //facendo così, è un modo semplice per gestire gli errori di scrittura dei comandi (lss non viene trovato e restituisce un default command
        //in questo caso ls, ma che potrebbe essere un comando speciale "errore")
        return commands.getOrDefault(key, new LsCommand());
    }
}
