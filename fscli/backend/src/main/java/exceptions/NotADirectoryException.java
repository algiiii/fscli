package exceptions;

public class NotADirectoryException extends FSException {
    public NotADirectoryException(String message) {
        super(message);
    }

    public NotADirectoryException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new NotADirectoryException(cmd + ": not a directory: " + path, this);
    }
}
