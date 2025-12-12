package exceptions;

public class DirectoryAlreadyExist extends FSException {

    public DirectoryAlreadyExist(String message) {
        super(message);
    }

    public DirectoryAlreadyExist(String message, Throwable cause) {
        super(message, cause);
    }

    @Override
    public FSException wrap(String cmd, String path) {
        return new DirectoryAlreadyExist(cmd + "Directory already exist, impossibile to create" + path);
    }

}
