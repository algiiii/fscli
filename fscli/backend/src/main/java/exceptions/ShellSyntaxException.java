package exceptions;

public class ShellSyntaxException extends FSException {
    public ShellSyntaxException(String message) {
        super(message);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new ShellSyntaxException("shell syntax Error ");
    }
}
