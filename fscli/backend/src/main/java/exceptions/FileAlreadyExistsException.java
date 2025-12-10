package exceptions;

public class FileAlreadyExistsException extends FSException {
    public FileAlreadyExistsException(String message) {
        super(message);
    }
}
