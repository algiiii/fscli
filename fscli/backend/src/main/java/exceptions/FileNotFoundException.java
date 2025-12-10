package exceptions;

public class FileNotFoundException extends FSException {
    public FileNotFoundException(String message) {
        super(message);
    }

    public FileNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new FileNotFoundException(cmd + ": file not found: " + path, this);
    }
}
