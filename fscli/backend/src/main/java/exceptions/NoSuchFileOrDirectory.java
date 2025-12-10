package exceptions;

public class NoSuchFileOrDirectory extends FSException {
    public NoSuchFileOrDirectory(String message) {
        super(message);
    }
}
