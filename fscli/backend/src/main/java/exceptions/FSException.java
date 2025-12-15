package exceptions;

public abstract class FSException extends Exception {
    public FSException(String message) {
        super(message);
    }

    public FSException(String message, Throwable cause) {
        super(message, cause);
    }

    public abstract FSException wrap(String cmd, String path);
}
