package business.FileSystem.dto;

public class FileDTO extends FSObjectDTO {
    private String extension;

    public FileDTO() {
    }

    @Override
    public <T> T accept(FSDTOVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public FileDTO(String name, String extension) {
        super(name);
        this.extension = extension;
    }

    public String getExtension() {
        return extension;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }
}

