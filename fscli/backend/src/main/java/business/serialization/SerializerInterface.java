package business.serialization;

import business.FileSystem.dto.FileSystemDTO;
import com.google.inject.ImplementedBy;

import java.io.File;
import java.io.IOException;

@ImplementedBy(JsonSerializerBusiness.class)
public interface SerializerInterface {
    void saveToFile(FileSystemDTO dto, java.io.File file) throws IOException;

    FileSystemDTO loadFromFile(File file) throws IOException;
}
