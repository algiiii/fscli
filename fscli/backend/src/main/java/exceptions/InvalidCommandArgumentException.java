package exceptions;

public class InvalidCommandArgumentException extends FSException {
    public InvalidCommandArgumentException(String message) {
        super(message);
    }
}
