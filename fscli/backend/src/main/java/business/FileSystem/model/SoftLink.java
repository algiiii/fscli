package business.FileSystem.model;

public class SoftLink extends FSObject {
    private final String targetPath;

    public SoftLink(String name, String targetPath) {
        super(name);
        this.targetPath = targetPath;
    }

    public String getTargetPath() {
        return targetPath;
    }

    @Override
    public <T> T accept(FsVisitor<T> visitor) {
        return visitor.visit(this);
    }
}
