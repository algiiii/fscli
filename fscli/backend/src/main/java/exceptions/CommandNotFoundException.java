package exceptions;

public class CommandNotFoundException extends Exception {
    public CommandNotFoundException() {
        super("fscli: command not found\n");
    }
}
