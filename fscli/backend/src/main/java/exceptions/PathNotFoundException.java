package exceptions;

public class PathNotFoundException extends FSException {
    public PathNotFoundException(String message) {
        super(message);
    }

    public PathNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new PathNotFoundException(cmd + ": not a directory: " + path, this);
    }

}
