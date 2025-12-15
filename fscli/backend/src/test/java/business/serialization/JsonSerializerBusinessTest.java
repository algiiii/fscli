package business.serialization;

import business.FileSystem.dto.FileSystemDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("JsonSerializerBusiness Tests")
class JsonSerializerBusinessTest {

    private JsonSerializerBusiness serializer;

    @TempDir
    Path tempDir;

    @BeforeEach
    void setUp() {
        serializer = new JsonSerializerBusiness();
    }

    @Nested
    @DisplayName("Save To File Tests")
    class SaveToFileTests {

        @Test
        @DisplayName("saves DTO to file successfully")
        void savesToFileSuccessfully() throws IOException {
            FileSystemDTO dto = createTestDTO();
            File file = tempDir.resolve("test.json").toFile();

            serializer.saveToFile(dto, file);

            assertTrue(file.exists());
            assertTrue(file.length() > 0);
        }

        @Test
        @DisplayName("overwrites existing file")
        void overwritesExistingFile() throws IOException {
            File file = tempDir.resolve("test.json").toFile();
            FileSystemDTO dto1 = createTestDTO();
            dto1.setRootInodeId(1);
            FileSystemDTO dto2 = createTestDTO();
            dto2.setRootInodeId(2);

            serializer.saveToFile(dto1, file);
            long size1 = file.length();

            serializer.saveToFile(dto2, file);

            assertTrue(file.exists());
            // File should still exist and be accessible
        }

        @Test
        @DisplayName("throws IOException for invalid path")
        void throwsForInvalidPath() {
            FileSystemDTO dto = createTestDTO();
            File invalidFile = new File("/nonexistent/path/test.json");

            assertThrows(IOException.class, () -> serializer.saveToFile(dto, invalidFile));
        }
    }

    @Nested
    @DisplayName("Load From File Tests")
    class LoadFromFileTests {

        @Test
        @DisplayName("loads DTO from file successfully")
        void loadsFromFileSuccessfully() throws IOException {
            FileSystemDTO originalDto = createTestDTO();
            originalDto.setRootInodeId(42);
            originalDto.setCurrentWorkingDirectory(10);
            File file = tempDir.resolve("test.json").toFile();

            serializer.saveToFile(originalDto, file);
            FileSystemDTO loadedDto = serializer.loadFromFile(file);

            assertEquals(42, loadedDto.getRootInodeId());
            assertEquals(10, loadedDto.getCurrentWorkingDirectory());
        }

        @Test
        @DisplayName("throws IOException for nonexistent file")
        void throwsForNonexistentFile() {
            File nonexistent = tempDir.resolve("nonexistent.json").toFile();

            assertThrows(IOException.class, () -> serializer.loadFromFile(nonexistent));
        }

        @Test
        @DisplayName("preserves all DTO fields")
        void preservesAllFields() throws IOException {
            FileSystemDTO originalDto = createTestDTO();
            originalDto.setRootInodeId(1);
            originalDto.setCurrentWorkingDirectory(5);
            originalDto.setNextInodeId(100);
            File file = tempDir.resolve("test.json").toFile();

            serializer.saveToFile(originalDto, file);
            FileSystemDTO loadedDto = serializer.loadFromFile(file);

            assertEquals(originalDto.getRootInodeId(), loadedDto.getRootInodeId());
            assertEquals(originalDto.getCurrentWorkingDirectory(), loadedDto.getCurrentWorkingDirectory());
            assertEquals(originalDto.getNextInodeId(), loadedDto.getNextInodeId());
        }
    }

    @Nested
    @DisplayName("Round Trip Tests")
    class RoundTripTests {

        @Test
        @DisplayName("saves and loads empty DTO")
        void savesAndLoadsEmptyDto() throws IOException {
            FileSystemDTO dto = new FileSystemDTO();
            File file = tempDir.resolve("empty.json").toFile();

            serializer.saveToFile(dto, file);
            FileSystemDTO loaded = serializer.loadFromFile(file);

            assertNotNull(loaded);
        }

        @Test
        @DisplayName("multiple save/load cycles preserve data")
        void multipleCyclesPreserveData() throws IOException {
            FileSystemDTO dto = createTestDTO();
            dto.setRootInodeId(99);
            File file = tempDir.resolve("multi.json").toFile();

            for (int i = 0; i < 3; i++) {
                serializer.saveToFile(dto, file);
                dto = serializer.loadFromFile(file);
            }

            assertEquals(99, dto.getRootInodeId());
        }
    }

    private FileSystemDTO createTestDTO() {
        FileSystemDTO dto = new FileSystemDTO();
        dto.setInodes(new HashMap<>());
        dto.setDataStore(new HashMap<>());
        return dto;
    }
}
