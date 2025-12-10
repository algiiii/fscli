package exceptions;

public class InvalidCommandArgumentException extends FSException {
    public InvalidCommandArgumentException(String message) {
        super(message);
    }

    public InvalidCommandArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new InvalidCommandArgumentException(cmd + ": invalid command argument: " + path, this);
    }
}
