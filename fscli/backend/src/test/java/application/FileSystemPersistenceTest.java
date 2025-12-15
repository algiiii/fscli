package application;

import application.persistence.FileSystemPersistence;
import business.FileSystem.dto.FileSystemDTO;
import business.serialization.FileSystemSnapshotInterface;
import business.serialization.SerializerInterface;
import exceptions.FSException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("FileSystemPersistence Tests")
class FileSystemPersistenceTest {

    @Mock
    private FileSystemSnapshotInterface snapshot;

    @Mock
    private SerializerInterface serializer;

    @InjectMocks
    private FileSystemPersistence persistence;

    private File testFile;

    @BeforeEach
    void setUp() {
        testFile = new File("/tmp/test_filesystem.json");
    }

    @Nested
    @DisplayName("Save Tests")
    class SaveTests {

        @Test
        @DisplayName("saveToFile creates snapshot and saves")
        void saveToFile_createsSnapshotAndSaves() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(snapshot.createSnapshot()).thenReturn(dto);

            persistence.saveToFile(testFile);

            verify(snapshot).createSnapshot();
            verify(serializer).saveToFile(dto, testFile);
        }

        @Test
        @DisplayName("saveToFile sets current file")
        void saveToFile_setsCurrentFile() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(snapshot.createSnapshot()).thenReturn(dto);

            persistence.saveToFile(testFile);

            assertEquals(testFile, persistence.getCurrentFile());
        }

        @Test
        @DisplayName("saveToFile clears unsaved changes flag")
        void saveToFile_clearsUnsavedChangesFlag() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(snapshot.createSnapshot()).thenReturn(dto);

            persistence.markAsModified();
            assertTrue(persistence.hasUnsavedChanges());

            persistence.saveToFile(testFile);

            assertFalse(persistence.hasUnsavedChanges());
        }

        @Test
        @DisplayName("saveToFile throws IOException on serializer error")
        void saveToFile_throwsIOExceptionOnError() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(snapshot.createSnapshot()).thenReturn(dto);
            doThrow(new IOException("Write error")).when(serializer).saveToFile(dto, testFile);

            assertThrows(IOException.class, () -> persistence.saveToFile(testFile));
        }
    }

    @Nested
    @DisplayName("Load Tests")
    class LoadTests {

        @Test
        @DisplayName("loadFromFile loads and restores snapshot")
        void loadFromFile_loadsAndRestoresSnapshot() throws IOException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(serializer.loadFromFile(testFile)).thenReturn(dto);

            persistence.loadFromFile(testFile);

            verify(serializer).loadFromFile(testFile);
            verify(snapshot).restoreSnapshot(dto);
        }

        @Test
        @DisplayName("loadFromFile sets current file")
        void loadFromFile_setsCurrentFile() throws IOException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(serializer.loadFromFile(testFile)).thenReturn(dto);

            persistence.loadFromFile(testFile);

            assertEquals(testFile, persistence.getCurrentFile());
        }

        @Test
        @DisplayName("loadFromFile clears unsaved changes flag")
        void loadFromFile_clearsUnsavedChangesFlag() throws IOException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(serializer.loadFromFile(testFile)).thenReturn(dto);

            persistence.markAsModified();
            assertTrue(persistence.hasUnsavedChanges());

            persistence.loadFromFile(testFile);

            assertFalse(persistence.hasUnsavedChanges());
        }

        @Test
        @DisplayName("loadFromFile throws IOException on serializer error")
        void loadFromFile_throwsIOExceptionOnError() throws IOException {
            when(serializer.loadFromFile(testFile)).thenThrow(new IOException("Read error"));

            assertThrows(IOException.class, () -> persistence.loadFromFile(testFile));
        }
    }

    @Nested
    @DisplayName("State Management Tests")
    class StateManagementTests {

        @Test
        @DisplayName("getCurrentFile returns null initially")
        void getCurrentFile_returnsNullInitially() {
            assertNull(persistence.getCurrentFile());
        }

        @Test
        @DisplayName("hasUnsavedChanges returns false initially")
        void hasUnsavedChanges_returnsFalseInitially() {
            assertFalse(persistence.hasUnsavedChanges());
        }

        @Test
        @DisplayName("markAsModified sets unsaved changes flag")
        void markAsModified_setsUnsavedChangesFlag() {
            persistence.markAsModified();

            assertTrue(persistence.hasUnsavedChanges());
        }

        @Test
        @DisplayName("multiple markAsModified calls maintain flag")
        void multipleMarkAsModified_maintainsFlag() {
            persistence.markAsModified();
            persistence.markAsModified();
            persistence.markAsModified();

            assertTrue(persistence.hasUnsavedChanges());
        }
    }

    @Nested
    @DisplayName("Integration Scenarios")
    class IntegrationScenarios {

        @Test
        @DisplayName("save after load updates current file")
        void saveAfterLoad_updatesCurrentFile() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            File loadFile = new File("/tmp/load.json");
            File saveFile = new File("/tmp/save.json");

            when(serializer.loadFromFile(loadFile)).thenReturn(dto);
            when(snapshot.createSnapshot()).thenReturn(dto);

            persistence.loadFromFile(loadFile);
            assertEquals(loadFile, persistence.getCurrentFile());

            persistence.saveToFile(saveFile);
            assertEquals(saveFile, persistence.getCurrentFile());
        }

        @Test
        @DisplayName("modify then save clears flag")
        void modifyThenSave_clearsFlag() throws IOException, FSException {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(snapshot.createSnapshot()).thenReturn(dto);

            persistence.markAsModified();
            assertTrue(persistence.hasUnsavedChanges());

            persistence.saveToFile(testFile);
            assertFalse(persistence.hasUnsavedChanges());
        }
    }
}
