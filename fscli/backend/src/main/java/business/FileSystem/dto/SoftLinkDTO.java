package business.FileSystem.dto;

public class SoftLinkDTO extends FSObjectDTO {
    private String targetPath;

    public SoftLinkDTO() {
    }

    @Override
    public <T> T accept(FSDTOVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public SoftLinkDTO(String name, String targetPath) {
        super(name);
        this.targetPath = targetPath;
    }

    public String getTargetPath() {
        return targetPath;
    }

    public void setTargetPath(String targetPath) {
        this.targetPath = targetPath;
    }
}

