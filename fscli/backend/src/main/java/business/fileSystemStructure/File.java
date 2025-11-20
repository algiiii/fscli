package business.fileSystemStructure;

public class File extends FSObject {
    //estensione

    private String extension;


    public File(String name, Directory parent, String extension) {
        super(name, parent);
        this.extension = extension;

    }

    String getExtension() {
        return this.extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }
}
