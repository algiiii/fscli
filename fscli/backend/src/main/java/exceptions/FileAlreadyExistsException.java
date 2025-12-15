package exceptions;

public class FileAlreadyExistsException extends FSException {
    public FileAlreadyExistsException(String message) {
        super(message);
    }

    public FileAlreadyExistsException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new FileAlreadyExistsException(cmd + ": file already exists: " + path, this);
    }
}
