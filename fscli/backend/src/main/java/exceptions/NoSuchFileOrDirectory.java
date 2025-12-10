package exceptions;

public class NoSuchFileOrDirectory extends FSException {
    public NoSuchFileOrDirectory(String message) {
        super(message);
    }


    public NoSuchFileOrDirectory(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new NoSuchFileOrDirectory(cmd + ": no such file or directory: " + path, this);
    }


}
