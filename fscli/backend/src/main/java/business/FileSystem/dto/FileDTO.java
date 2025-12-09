package business.FileSystem.dto;

public class FileDTO extends FSObjectDTO {
    private String extension;

    public FileDTO() {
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

