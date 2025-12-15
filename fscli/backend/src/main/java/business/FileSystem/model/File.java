package business.FileSystem.model;

public class File extends FSObject {
    private String extension;

    public File(String name, String extension) {
        super(name);
        this.extension = extension;
    }

    public String getExtension() {
        return extension;
    }

    @Override
    public <T> T accept(FsVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
