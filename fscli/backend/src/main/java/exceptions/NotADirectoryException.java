package exceptions;

public class NotADirectoryException extends FSException {
    public NotADirectoryException(String message) {
        super(message);
    }
}
