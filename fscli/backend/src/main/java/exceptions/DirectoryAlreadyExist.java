package exceptions;

public class DirectoryAlreadyExist extends RuntimeException {
  public DirectoryAlreadyExist(String message) {
    super(message);
  }
}
