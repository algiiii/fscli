package business.FileSystem.dto;

import business.FileSystem.model.FSType;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "objectType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = DirectoryDTO.class, name = "DIRECTORY"),
        @JsonSubTypes.Type(value = FileDTO.class, name = "FILE"),
        @JsonSubTypes.Type(value = SoftLinkDTO.class, name = "SOFT_LINK")
})
public abstract class FSObjectDTO {
    private String name;

    public FSObjectDTO() {
    }

    public FSObjectDTO(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract <T> T accept(FSDTOVisitor<T> visitor);
}

