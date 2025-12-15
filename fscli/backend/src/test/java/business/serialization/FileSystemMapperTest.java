package business.serialization;

import business.FileSystem.dto.*;
import business.FileSystem.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("FileSystemMapper Tests")
class FileSystemMapperTest {

    private FileSystemMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new FileSystemMapper();
    }

    @Nested
    @DisplayName("ToFileSystemDTO Tests")
    class ToFileSystemDTOTests {

        @Test
        @DisplayName("converts empty filesystem to DTO")
        void convertsEmptyFilesystem() {
            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(1);

                FileSystemDTO dto = mapper.toFileSystemDTO(0, 0, new HashMap<>(), new HashMap<>());

                assertEquals(0, dto.getRootInodeId());
                assertEquals(0, dto.getCurrentWorkingDirectory());
                assertTrue(dto.getInodes().isEmpty());
                assertTrue(dto.getDataStore().isEmpty());
            }
        }

        @Test
        @DisplayName("converts inodes correctly")
        void convertsInodesCorrectly() {
            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(5);

                Map<Integer, Inode> inodes = new HashMap<>();
                Inode inode = new Inode(1, FSType.FILE, 1);
                inodes.put(1, inode);

                FileSystemDTO dto = mapper.toFileSystemDTO(0, 0, inodes, new HashMap<>());

                assertEquals(1, dto.getInodes().size());
                InodeDTO inodeDTO = dto.getInodes().get(1);
                assertEquals(1, inodeDTO.getId());
                assertEquals(FSType.FILE, inodeDTO.getType());
            }
        }

        @Test
        @DisplayName("converts File to FileDTO")
        void convertsFileToDTO() {
            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(1);

                Map<Integer, FSObject> dataStore = new HashMap<>();
                File file = new File("test", "txt");
                dataStore.put(1, file);

                FileSystemDTO dto = mapper.toFileSystemDTO(0, 0, new HashMap<>(), dataStore);

                assertEquals(1, dto.getDataStore().size());
                assertInstanceOf(FileDTO.class, dto.getDataStore().get(1));
                FileDTO fileDTO = (FileDTO) dto.getDataStore().get(1);
                assertEquals("test", fileDTO.getName());
                assertEquals("txt", fileDTO.getExtension());
            }
        }

        @Test
        @DisplayName("converts Directory to DirectoryDTO")
        void convertsDirectoryToDTO() {
            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(1);

                Map<Integer, FSObject> dataStore = new HashMap<>();
                Directory dir = new Directory("mydir");
                dir.addNewEntry("child", 2);
                dataStore.put(1, dir);

                FileSystemDTO dto = mapper.toFileSystemDTO(0, 0, new HashMap<>(), dataStore);

                assertEquals(1, dto.getDataStore().size());
                assertInstanceOf(DirectoryDTO.class, dto.getDataStore().get(1));
                DirectoryDTO dirDTO = (DirectoryDTO) dto.getDataStore().get(1);
                assertEquals("mydir", dirDTO.getName());
                assertEquals(1, dirDTO.getEntries().size());
            }
        }

        @Test
        @DisplayName("converts SoftLink to SoftLinkDTO")
        void convertsSoftLinkToDTO() {
            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(1);

                Map<Integer, FSObject> dataStore = new HashMap<>();
                SoftLink link = new SoftLink("mylink", "/target/path");
                dataStore.put(1, link);

                FileSystemDTO dto = mapper.toFileSystemDTO(0, 0, new HashMap<>(), dataStore);

                assertEquals(1, dto.getDataStore().size());
                assertInstanceOf(SoftLinkDTO.class, dto.getDataStore().get(1));
                SoftLinkDTO linkDTO = (SoftLinkDTO) dto.getDataStore().get(1);
                assertEquals("mylink", linkDTO.getName());
                assertEquals("/target/path", linkDTO.getTargetPath());
            }
        }
    }

    @Nested
    @DisplayName("ToModelInodes Tests")
    class ToModelInodesTests {

        @Test
        @DisplayName("converts empty map")
        void convertsEmptyMap() {
            Map<Integer, Inode> result = mapper.toModelInodes(new HashMap<>());

            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("converts InodeDTO to Inode")
        void convertsInodeDTOToInode() {
            Map<Integer, InodeDTO> dtos = new HashMap<>();
            dtos.put(1, new InodeDTO(1, FSType.FILE, 2));
            dtos.put(2, new InodeDTO(2, FSType.DIRECTORY, 1));

            Map<Integer, Inode> result = mapper.toModelInodes(dtos);

            assertEquals(2, result.size());
            assertEquals(1, result.get(1).getId());
            assertEquals(FSType.FILE, result.get(1).getType());
            assertEquals(2, result.get(1).getLinkCount());
        }
    }

    @Nested
    @DisplayName("ToModelDataStore Tests")
    class ToModelDataStoreTests {

        @Test
        @DisplayName("converts empty map")
        void convertsEmptyMap() {
            Map<Integer, FSObject> result = mapper.toModelDataStore(new HashMap<>());

            assertTrue(result.isEmpty());
        }

        @Test
        @DisplayName("converts FileDTO to File")
        void convertsFileDTOToFile() {
            Map<Integer, FSObjectDTO> dtos = new HashMap<>();
            dtos.put(1, new FileDTO("test", "txt"));

            Map<Integer, FSObject> result = mapper.toModelDataStore(dtos);

            assertEquals(1, result.size());
            assertInstanceOf(File.class, result.get(1));
            File file = (File) result.get(1);
            assertEquals("test", file.getName());
            assertEquals("txt", file.getExtension());
        }

        @Test
        @DisplayName("converts DirectoryDTO to Directory")
        void convertsDirectoryDTOToDirectory() {
            Map<Integer, FSObjectDTO> dtos = new HashMap<>();
            DirectoryDTO dirDTO = new DirectoryDTO();
            dirDTO.setName("mydir");
            dirDTO.setEntries(List.of(new DirectoryEntryDTO(2, "child")));
            dtos.put(1, dirDTO);

            Map<Integer, FSObject> result = mapper.toModelDataStore(dtos);

            assertEquals(1, result.size());
            assertInstanceOf(Directory.class, result.get(1));
            Directory dir = (Directory) result.get(1);
            assertEquals("mydir", dir.getName());
        }

        @Test
        @DisplayName("converts SoftLinkDTO to SoftLink")
        void convertsSoftLinkDTOToSoftLink() {
            Map<Integer, FSObjectDTO> dtos = new HashMap<>();
            dtos.put(1, new SoftLinkDTO("mylink", "/target"));

            Map<Integer, FSObject> result = mapper.toModelDataStore(dtos);

            assertEquals(1, result.size());
            assertInstanceOf(SoftLink.class, result.get(1));
            SoftLink link = (SoftLink) result.get(1);
            assertEquals("mylink", link.getName());
            assertEquals("/target", link.getTargetPath());
        }

        @Test
        @DisplayName("handles null entries in DirectoryDTO")
        void handlesNullEntriesInDirectoryDTO() {
            Map<Integer, FSObjectDTO> dtos = new HashMap<>();
            DirectoryDTO dirDTO = new DirectoryDTO();
            dirDTO.setName("emptydir");
            dirDTO.setEntries(null);
            dtos.put(1, dirDTO);

            Map<Integer, FSObject> result = mapper.toModelDataStore(dtos);

            assertEquals(1, result.size());
            assertInstanceOf(Directory.class, result.get(1));
        }
    }

    @Nested
    @DisplayName("Visitor Pattern Tests")
    class VisitorPatternTests {

        @Test
        @DisplayName("File visit returns correct DTO")
        void fileVisitReturnsCorrectDTO() {
            File file = new File("doc", "pdf");

            FSObjectDTO result = mapper.visit(file);

            assertInstanceOf(FileDTO.class, result);
            assertEquals("doc", ((FileDTO) result).getName());
        }

        @Test
        @DisplayName("Directory visit returns correct DTO")
        void directoryVisitReturnsCorrectDTO() {
            Directory dir = new Directory("folder");
            dir.addNewEntry("file1", 1);
            dir.addNewEntry("file2", 2);

            FSObjectDTO result = mapper.visit(dir);

            assertInstanceOf(DirectoryDTO.class, result);
            DirectoryDTO dirDTO = (DirectoryDTO) result;
            assertEquals("folder", dirDTO.getName());
            assertEquals(2, dirDTO.getEntries().size());
        }

        @Test
        @DisplayName("SoftLink visit returns correct DTO")
        void softLinkVisitReturnsCorrectDTO() {
            SoftLink link = new SoftLink("shortcut", "/path/to/target");

            FSObjectDTO result = mapper.visit(link);

            assertInstanceOf(SoftLinkDTO.class, result);
            SoftLinkDTO linkDTO = (SoftLinkDTO) result;
            assertEquals("shortcut", linkDTO.getName());
            assertEquals("/path/to/target", linkDTO.getTargetPath());
        }

        @Test
        @DisplayName("FileDTO visit returns correct model")
        void fileDTOVisitReturnsCorrectModel() {
            FileDTO fileDTO = new FileDTO("readme", "md");

            FSObject result = mapper.visit(fileDTO);

            assertInstanceOf(File.class, result);
            File file = (File) result;
            assertEquals("readme", file.getName());
            assertEquals("md", file.getExtension());
        }

        @Test
        @DisplayName("SoftLinkDTO visit returns correct model")
        void softLinkDTOVisitReturnsCorrectModel() {
            SoftLinkDTO linkDTO = new SoftLinkDTO("alias", "/original");

            FSObject result = mapper.visit(linkDTO);

            assertInstanceOf(SoftLink.class, result);
            SoftLink link = (SoftLink) result;
            assertEquals("alias", link.getName());
            assertEquals("/original", link.getTargetPath());
        }
    }
}
