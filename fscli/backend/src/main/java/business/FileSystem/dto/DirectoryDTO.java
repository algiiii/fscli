package business.FileSystem.dto;

import java.util.ArrayList;
import java.util.List;

public class DirectoryDTO extends FSObjectDTO {
    private List<DirectoryEntryDTO> entries;

    public DirectoryDTO() {
        this.entries = new ArrayList<>();
    }

    @Override
    public <T> T accept(FSDTOVisitor<T> visitor) {
        return visitor.visit(this);
    }

    public DirectoryDTO(String name, List<DirectoryEntryDTO> entries) {
        super(name);
        this.entries = entries != null ? entries : new ArrayList<>();
    }

    public List<DirectoryEntryDTO> getEntries() {
        return entries;
    }

    public void setEntries(List<DirectoryEntryDTO> entries) {
        this.entries = entries;
    }
}

