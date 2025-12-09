package business;

import business.FileSystem.dto.FileSystemDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.File;
import java.io.IOException;

/**
 * Business class for serializing and deserializing the filesystem to/from JSON.
 */
public class JsonSerializerBusiness {

    private static JsonSerializerBusiness instance;
    private final ObjectMapper objectMapper;

    private JsonSerializerBusiness() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    public static JsonSerializerBusiness getInstance() {
        if (instance == null) {
            instance = new JsonSerializerBusiness();
        }
        return instance;
    }

    /**
     * Serializes a FileSystemDTO to a JSON file.
     *
     * @param fileSystemDTO the filesystem data to serialize
     * @param file          the target file to write to
     * @throws IOException if an I/O error occurs during writing
     */
    public void saveToFile(FileSystemDTO fileSystemDTO, File file) throws IOException {
        objectMapper.writeValue(file, fileSystemDTO);
    }

    /**
     * Serializes a FileSystemDTO to a JSON string.
     *
     * @param fileSystemDTO the filesystem data to serialize
     * @return the JSON string representation
     * @throws IOException if serialization fails
     */
    public String toJsonString(FileSystemDTO fileSystemDTO) throws IOException {
        return objectMapper.writeValueAsString(fileSystemDTO);
    }
}
