package business.fileSystemStructure;

public class File extends FSObject {
    private String extension;

    public File(String name, String extension) {
        super(name, FSType.FILE);
        this.extension = extension;
    }
}
