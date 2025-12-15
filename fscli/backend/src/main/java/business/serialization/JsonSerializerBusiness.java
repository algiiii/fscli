package business.serialization;

import business.FileSystem.dto.FileSystemDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.io.File;
import java.io.IOException;

@Singleton
public class JsonSerializerBusiness implements SerializerInterface {

    private final ObjectMapper objectMapper;

    @Inject
    public JsonSerializerBusiness() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    @Override
    public void saveToFile(FileSystemDTO dto, File file) throws IOException {
        objectMapper.writeValue(file, dto);
    }

    @Override
    public FileSystemDTO loadFromFile(File file) throws IOException {
        return objectMapper.readValue(file, FileSystemDTO.class);
    }
}
