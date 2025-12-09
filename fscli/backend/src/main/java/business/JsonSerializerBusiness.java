package business;

import business.FileSystem.dto.FileSystemDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.inject.Singleton;

import java.io.File;
import java.io.IOException;

@Singleton
public class JsonSerializerBusiness {

    private final ObjectMapper objectMapper;

    public JsonSerializerBusiness() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public void saveToFile(FileSystemDTO fileSystemDTO, File file) throws IOException {
        objectMapper.writeValue(file, fileSystemDTO);
    }

    public String toJsonString(FileSystemDTO fileSystemDTO) throws IOException {
        return objectMapper.writeValueAsString(fileSystemDTO);
    }

    public FileSystemDTO loadFromFile(File file) throws IOException {
        return objectMapper.readValue(file, FileSystemDTO.class);
    }

    public FileSystemDTO fromJsonString(String json) throws IOException {
        return objectMapper.readValue(json, FileSystemDTO.class);
    }
}
