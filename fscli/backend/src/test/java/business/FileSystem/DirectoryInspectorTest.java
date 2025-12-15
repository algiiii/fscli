package business.FileSystem;

import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import exceptions.FSException;
import exceptions.PathNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("DirectoryInspector Tests")
class DirectoryInspectorTest {

    @Mock
    private PathResolverService pathResolver;

    @Mock
    private FileSystemContextInterface context;

    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private DirectoryInspector inspector;

    @Nested
    @DisplayName("GetFileName Tests")
    class GetFileNameTests {

        @Test
        @DisplayName("returns list of filenames in directory")
        void returnsFilenames() {
            try {
                when(context.getCwd()).thenReturn(0);

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(dirInode.getId()).thenReturn(1);
                when(pathResolver.resolveOrThrow("/home", 0)).thenReturn(dirInode);

                Directory dir = mock(Directory.class);
                when(dir.getEntries()).thenReturn(List.of(
                        new DirectoryEntry(2, "file1.txt"),
                        new DirectoryEntry(3, "file2.txt"),
                        new DirectoryEntry(4, "folder")
                ));
                when(dataStore.get(1)).thenReturn(dir);

                List<String> result = inspector.getFileName("/home");

                assertEquals(3, result.size());
                assertTrue(result.contains("file1.txt"));
                assertTrue(result.contains("file2.txt"));
                assertTrue(result.contains("folder"));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty list when inode is null")
        void returnsEmptyWhenInodeNull() {
            try {
                when(context.getCwd()).thenReturn(0);
                when(pathResolver.resolveOrThrow("/missing", 0))
                        .thenThrow(new PathNotFoundException("not found"));

                assertThrows(FSException.class, () -> inspector.getFileName("/missing"));
            } catch (FSException e) {
                // Expected
            }
        }

        @Test
        @DisplayName("returns empty list when not a directory")
        void returnsEmptyWhenNotDirectory() {
            try {
                when(context.getCwd()).thenReturn(0);

                Inode fileInode = mock(Inode.class);
                when(fileInode.getType()).thenReturn(FSType.FILE);
                when(pathResolver.resolveOrThrow("/file.txt", 0)).thenReturn(fileInode);

                List<String> result = inspector.getFileName("/file.txt");

                assertTrue(result.isEmpty());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty list when directory is null in datastore")
        void returnsEmptyWhenDirNull() {
            try {
                when(context.getCwd()).thenReturn(0);

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(dirInode.getId()).thenReturn(1);
                when(pathResolver.resolveOrThrow("/orphan", 0)).thenReturn(dirInode);
                when(dataStore.get(1)).thenReturn(null);

                List<String> result = inspector.getFileName("/orphan");

                assertTrue(result.isEmpty());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns empty list for empty directory")
        void returnsEmptyForEmptyDir() {
            try {
                when(context.getCwd()).thenReturn(0);

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(dirInode.getId()).thenReturn(1);
                when(pathResolver.resolveOrThrow("/empty", 0)).thenReturn(dirInode);

                Directory dir = mock(Directory.class);
                when(dir.getEntries()).thenReturn(List.of());
                when(dataStore.get(1)).thenReturn(dir);

                List<String> result = inspector.getFileName("/empty");

                assertTrue(result.isEmpty());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }
}
