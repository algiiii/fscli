package business.serialization;

import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.dto.FileSystemDTO;
import business.FileSystem.model.FSObject;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("FileSystemSnapshot Tests")
class FileSystemSnapshotTest {

    @Mock
    private InodeRepositoryInterface inodeRepo;

    @Mock
    private DataStoreInterface dataStore;

    @Mock
    private FileSystemContextInterface context;

    @Mock
    private FileSystemMapperInterface mapper;

    @InjectMocks
    private FileSystemSnapshot snapshot;

    @Nested
    @DisplayName("Create Snapshot Tests")
    class CreateSnapshotTests {

        @Test
        @DisplayName("creates snapshot with correct data")
        void createsSnapshotWithCorrectData() {
            // Setup
            int rootInode = 0;
            int cwd = 5;
            Map<Integer, Inode> inodes = new HashMap<>();
            Map<Integer, FSObject> dataStoreMap = new HashMap<>();
            FileSystemDTO expectedDto = mock(FileSystemDTO.class);

            when(context.getRootInode()).thenReturn(rootInode);
            when(context.getCwd()).thenReturn(cwd);
            when(inodeRepo.getAll()).thenReturn(inodes);
            when(dataStore.getAll()).thenReturn(dataStoreMap);
            when(mapper.toFileSystemDTO(rootInode, cwd, inodes, dataStoreMap)).thenReturn(expectedDto);

            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(100);

                FileSystemDTO result = snapshot.createSnapshot();

                assertSame(expectedDto, result);
                verify(expectedDto).setNextInodeId(100);
            }
        }

        @Test
        @DisplayName("uses mapper correctly")
        void usesMapperCorrectly() {
            when(context.getRootInode()).thenReturn(0);
            when(context.getCwd()).thenReturn(1);
            when(inodeRepo.getAll()).thenReturn(new HashMap<>());
            when(dataStore.getAll()).thenReturn(new HashMap<>());
            when(mapper.toFileSystemDTO(anyInt(), anyInt(), any(), any())).thenReturn(mock(FileSystemDTO.class));

            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                mockedInode.when(Inode::getGeneralId).thenReturn(1);

                snapshot.createSnapshot();

                verify(mapper).toFileSystemDTO(eq(0), eq(1), any(), any());
            }
        }
    }

    @Nested
    @DisplayName("Restore Snapshot Tests")
    class RestoreSnapshotTests {

        @Test
        @DisplayName("restores snapshot by clearing and repopulating")
        void restoresSnapshotCorrectly() {
            // Setup
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(dto.getRootInodeId()).thenReturn(0);
            when(dto.getCurrentWorkingDirectory()).thenReturn(5);
            when(dto.getNextInodeId()).thenReturn(100);
            when(dto.getInodes()).thenReturn(new HashMap<>());
            when(dto.getDataStore()).thenReturn(new HashMap<>());

            Map<Integer, Inode> restoredInodes = new HashMap<>();
            Map<Integer, FSObject> restoredDataStore = new HashMap<>();
            when(mapper.toModelInodes(any())).thenReturn(restoredInodes);
            when(mapper.toModelDataStore(any())).thenReturn(restoredDataStore);

            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                snapshot.restoreSnapshot(dto);

                verify(inodeRepo).clear();
                verify(dataStore).clear();
                verify(context).setRootInode(0);
                verify(context).setCwd(5);
                mockedInode.verify(() -> Inode.setGeneralId(100));
            }
        }

        @Test
        @DisplayName("clears repositories before restoring")
        void clearsBeforeRestoring() {
            FileSystemDTO dto = mock(FileSystemDTO.class);
            when(dto.getInodes()).thenReturn(new HashMap<>());
            when(dto.getDataStore()).thenReturn(new HashMap<>());
            when(mapper.toModelInodes(any())).thenReturn(new HashMap<>());
            when(mapper.toModelDataStore(any())).thenReturn(new HashMap<>());

            try (MockedStatic<Inode> mockedInode = mockStatic(Inode.class)) {
                snapshot.restoreSnapshot(dto);

                // Verify clear is called first
                var inOrder = inOrder(inodeRepo, dataStore, mapper);
                inOrder.verify(inodeRepo).clear();
                inOrder.verify(dataStore).clear();
                inOrder.verify(mapper).toModelInodes(any());
            }
        }
    }
}
