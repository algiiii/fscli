package business.fileSystemStructure;

public class SoftLink extends FSObject {
    private String targetPath;

    public SoftLink(String name, String targetPath, Directory parent) {
        super(name, parent, FSType.LINK);
        this.targetPath = targetPath;
    }

    private String getTargetPath() {
        return this.targetPath;
    }

    @Override
    public boolean isDirectory() {
        return false;
    }
}
