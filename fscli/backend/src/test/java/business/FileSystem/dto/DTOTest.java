package business.FileSystem.dto;

import business.FileSystem.model.FSType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("DTO Classes Tests")
class DTOTest {

    @Nested
    @DisplayName("FileDTO Tests")
    class FileDTOTests {

        @Test
        @DisplayName("creates with name and extension")
        void createsWithNameAndExtension() {
            FileDTO dto = new FileDTO("test", "txt");

            assertEquals("test", dto.getName());
            assertEquals("txt", dto.getExtension());
        }

        @Test
        @DisplayName("accept calls visitor")
        void acceptCallsVisitor() {
            FileDTO dto = new FileDTO("file", "pdf");
            @SuppressWarnings("unchecked")
            FSDTOVisitor<String> visitor = mock(FSDTOVisitor.class);
            when(visitor.visit(dto)).thenReturn("visited");

            String result = dto.accept(visitor);

            assertEquals("visited", result);
        }

        @Test
        @DisplayName("setters update values")
        void settersUpdateValues() {
            FileDTO dto = new FileDTO();
            dto.setName("newname");
            dto.setExtension("doc");

            assertEquals("newname", dto.getName());
            assertEquals("doc", dto.getExtension());
        }
    }

    @Nested
    @DisplayName("DirectoryDTO Tests")
    class DirectoryDTOTests {

        @Test
        @DisplayName("creates with default constructor")
        void createsWithDefault() {
            DirectoryDTO dto = new DirectoryDTO();

            assertNull(dto.getName());
            // Entries might be null or empty list depending on implementation
            assertTrue(dto.getEntries() == null || dto.getEntries().isEmpty());
        }

        @Test
        @DisplayName("setters work correctly")
        void settersWork() {
            DirectoryDTO dto = new DirectoryDTO();
            dto.setName("mydir");
            dto.setEntries(List.of(new DirectoryEntryDTO(1, "file.txt")));

            assertEquals("mydir", dto.getName());
            assertEquals(1, dto.getEntries().size());
        }

        @Test
        @DisplayName("accept calls visitor")
        void acceptCallsVisitor() {
            DirectoryDTO dto = new DirectoryDTO();
            dto.setName("dir");
            @SuppressWarnings("unchecked")
            FSDTOVisitor<String> visitor = mock(FSDTOVisitor.class);
            when(visitor.visit(dto)).thenReturn("dir-visited");

            String result = dto.accept(visitor);

            assertEquals("dir-visited", result);
        }
    }

    @Nested
    @DisplayName("SoftLinkDTO Tests")
    class SoftLinkDTOTests {

        @Test
        @DisplayName("creates with name and target")
        void createsWithNameAndTarget() {
            SoftLinkDTO dto = new SoftLinkDTO("link", "/target");

            assertEquals("link", dto.getName());
            assertEquals("/target", dto.getTargetPath());
        }

        @Test
        @DisplayName("accept calls visitor")
        void acceptCallsVisitor() {
            SoftLinkDTO dto = new SoftLinkDTO("shortcut", "/path");
            @SuppressWarnings("unchecked")
            FSDTOVisitor<String> visitor = mock(FSDTOVisitor.class);
            when(visitor.visit(dto)).thenReturn("link-visited");

            String result = dto.accept(visitor);

            assertEquals("link-visited", result);
        }

        @Test
        @DisplayName("setters update values")
        void settersUpdateValues() {
            SoftLinkDTO dto = new SoftLinkDTO();
            dto.setName("alias");
            dto.setTargetPath("/new/target");

            assertEquals("alias", dto.getName());
            assertEquals("/new/target", dto.getTargetPath());
        }
    }

    @Nested
    @DisplayName("DirectoryEntryDTO Tests")
    class DirectoryEntryDTOTests {

        @Test
        @DisplayName("creates with id and name")
        void createsWithIdAndName() {
            DirectoryEntryDTO dto = new DirectoryEntryDTO(5, "entry");

            assertEquals(5, dto.getInodeId());
            assertEquals("entry", dto.getName());
        }

        @Test
        @DisplayName("default constructor creates empty")
        void defaultConstructor() {
            DirectoryEntryDTO dto = new DirectoryEntryDTO();

            assertEquals(0, dto.getInodeId());
            assertNull(dto.getName());
        }

        @Test
        @DisplayName("setters update values")
        void settersUpdateValues() {
            DirectoryEntryDTO dto = new DirectoryEntryDTO();
            dto.setInodeId(10);
            dto.setName("updated");

            assertEquals(10, dto.getInodeId());
            assertEquals("updated", dto.getName());
        }
    }

    @Nested
    @DisplayName("InodeDTO Tests")
    class InodeDTOTests {

        @Test
        @DisplayName("creates with all params")
        void createsWithAllParams() {
            InodeDTO dto = new InodeDTO(1, FSType.FILE, 2);

            assertEquals(1, dto.getId());
            assertEquals(FSType.FILE, dto.getType());
            assertEquals(2, dto.getLinkCount());
        }

        @Test
        @DisplayName("default constructor")
        void defaultConstructor() {
            InodeDTO dto = new InodeDTO();

            assertEquals(0, dto.getId());
            assertNull(dto.getType());
        }

        @Test
        @DisplayName("setters update values")
        void settersUpdateValues() {
            InodeDTO dto = new InodeDTO();
            dto.setId(42);
            dto.setType(FSType.DIRECTORY);
            dto.setLinkCount(3);

            assertEquals(42, dto.getId());
            assertEquals(FSType.DIRECTORY, dto.getType());
            assertEquals(3, dto.getLinkCount());
        }
    }

    @Nested
    @DisplayName("FileSystemDTO Tests")
    class FileSystemDTOTests {

        @Test
        @DisplayName("creates with all params constructor")
        void createsWithAllParams() {
            Map<Integer, InodeDTO> inodes = new HashMap<>();
            Map<Integer, FSObjectDTO> dataStore = new HashMap<>();

            FileSystemDTO dto = new FileSystemDTO(0, 5, 100, inodes, dataStore);

            assertEquals(0, dto.getRootInodeId());
            assertEquals(5, dto.getCurrentWorkingDirectory());
            assertEquals(100, dto.getNextInodeId());
        }

        @Test
        @DisplayName("default constructor")
        void defaultConstructor() {
            FileSystemDTO dto = new FileSystemDTO();

            assertEquals(0, dto.getRootInodeId());
            assertEquals(0, dto.getCurrentWorkingDirectory());
        }

        @Test
        @DisplayName("setters update values")
        void settersUpdateValues() {
            FileSystemDTO dto = new FileSystemDTO();
            dto.setRootInodeId(1);
            dto.setCurrentWorkingDirectory(10);
            dto.setNextInodeId(50);
            dto.setInodes(new HashMap<>());
            dto.setDataStore(new HashMap<>());

            assertEquals(1, dto.getRootInodeId());
            assertEquals(10, dto.getCurrentWorkingDirectory());
            assertEquals(50, dto.getNextInodeId());
            assertNotNull(dto.getInodes());
            assertNotNull(dto.getDataStore());
        }
    }
}
