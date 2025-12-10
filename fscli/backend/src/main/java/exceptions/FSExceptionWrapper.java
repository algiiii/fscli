package exceptions;

public class FSExceptionWrapper {
    public static FSException wrapFS(String cmd, String path, FSException e) {
        return e.wrap(cmd, path);
    }
}
