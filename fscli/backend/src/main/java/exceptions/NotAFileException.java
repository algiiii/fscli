package exceptions;

public class NotAFileException extends FSException {
    public NotAFileException(String message) {
        super(message);
    }

    public NotAFileException(String message, Throwable cause) {
        super(message, cause);
    }


    @Override
    public FSException wrap(String cmd, String path) {
        return null;
    }
}
