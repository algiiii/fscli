package business.FileSystem;

import business.FileSystem.model.*;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PathResolver Tests")
class PathResolverTest {

    @Mock
    private InodeRepositoryInterface inodeTable;

    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private PathResolver pathResolver;

    @BeforeEach
    void setUp() {
        pathResolver.setRootInodeId(0);
    }

    @Nested
    @DisplayName("GetParentPath Tests")
    class GetParentPathTests {

        @Test
        @DisplayName("returns dot for null path")
        void returnsDotForNull() {
            assertEquals(".", pathResolver.getParentPath(null));
        }

        @Test
        @DisplayName("returns dot for empty path")
        void returnsDotForEmpty() {
            assertEquals(".", pathResolver.getParentPath(""));
        }

        @Test
        @DisplayName("returns dot for simple filename")
        void returnsDotForSimpleFilename() {
            assertEquals(".", pathResolver.getParentPath("file.txt"));
        }

        @Test
        @DisplayName("returns root for path starting with slash")
        void returnsRootForSlashPath() {
            assertEquals("/", pathResolver.getParentPath("/file.txt"));
        }

        @Test
        @DisplayName("returns parent directory for nested path")
        void returnsParentForNestedPath() {
            assertEquals("/home/user", pathResolver.getParentPath("/home/user/file.txt"));
        }

        @Test
        @DisplayName("handles trailing slash")
        void handlesTrailingSlash() {
            assertEquals("/home", pathResolver.getParentPath("/home/user/"));
        }
    }

    @Nested
    @DisplayName("GetFileName Tests")
    class GetFileNameTests {

        @Test
        @DisplayName("returns filename from path")
        void returnsFilenameFromPath() {
            assertEquals("file.txt", pathResolver.getFileName("/home/user/file.txt"));
        }

        @Test
        @DisplayName("returns filename for simple name")
        void returnsFilenameForSimpleName() {
            assertEquals("file.txt", pathResolver.getFileName("file.txt"));
        }

        @Test
        @DisplayName("returns directory name")
        void returnsDirectoryName() {
            assertEquals("user", pathResolver.getFileName("/home/user"));
        }
    }

    @Nested
    @DisplayName("SplitFileName Tests")
    class SplitFileNameTests {

        @Test
        @DisplayName("splits name and extension")
        void splitsNameAndExtension() {
            String[] result = pathResolver.splitFileName("file.txt");

            assertEquals(2, result.length);
            assertEquals("file", result[0]);
            assertEquals("txt", result[1]);
        }

        @Test
        @DisplayName("handles multiple dots")
        void handlesMultipleDots() {
            String[] result = pathResolver.splitFileName("file.name.txt");

            assertEquals(3, result.length);
        }

        @Test
        @DisplayName("handles no extension")
        void handlesNoExtension() {
            String[] result = pathResolver.splitFileName("filename");

            assertEquals(1, result.length);
            assertEquals("filename", result[0]);
        }
    }

    @Nested
    @DisplayName("ResolvePath Tests")
    class ResolvePathTests {

        @Test
        @DisplayName("resolves root path")
        void resolvesRootPath() {
            try {
                Inode rootInode = mock(Inode.class);
                when(inodeTable.get(0)).thenReturn(rootInode);

                Inode result = pathResolver.resolvePath("/", 0);

                assertSame(rootInode, result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("resolves absolute path")
        void resolvesAbsolutePath() {
            try {
                // Setup root directory
                Inode rootInode = mock(Inode.class);
                when(rootInode.getType()).thenReturn(FSType.DIRECTORY);
                when(inodeTable.get(0)).thenReturn(rootInode);

                Directory rootDir = mock(Directory.class);
                DirectoryEntry homeEntry = new DirectoryEntry(1, "home");
                when(rootDir.getEntryByName("home")).thenReturn(homeEntry);
                when(dataStore.get(0)).thenReturn(rootDir);

                Inode homeInode = mock(Inode.class);
                when(inodeTable.get(1)).thenReturn(homeInode);

                Inode result = pathResolver.resolvePath("/home", 0);

                assertSame(homeInode, result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("resolves dot path to current")
        void resolvesDotPath() {
            try {
                Inode currentInode = mock(Inode.class);
                when(currentInode.getType()).thenReturn(FSType.DIRECTORY);
                when(inodeTable.get(5)).thenReturn(currentInode);

                Directory currentDir = mock(Directory.class);
                when(dataStore.get(5)).thenReturn(currentDir);

                Inode result = pathResolver.resolvePath(".", 5);

                assertSame(currentInode, result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("resolves dotdot path to parent")
        void resolvesDotDotPath() {
            try {
                Inode currentInode = mock(Inode.class);
                when(currentInode.getType()).thenReturn(FSType.DIRECTORY);
                when(inodeTable.get(5)).thenReturn(currentInode);

                Directory currentDir = mock(Directory.class);
                DirectoryEntry parentEntry = new DirectoryEntry(3, "..");
                when(currentDir.getEntryByName("..")).thenReturn(parentEntry);
                when(dataStore.get(5)).thenReturn(currentDir);

                Inode parentInode = mock(Inode.class);
                when(inodeTable.get(3)).thenReturn(parentInode);

                Inode result = pathResolver.resolvePath("..", 5);

                assertSame(parentInode, result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("throws NotADirectoryException when path component is not directory")
        void throwsWhenNotDirectory() {
            Inode fileInode = mock(Inode.class);
            when(fileInode.getType()).thenReturn(FSType.FILE);
            when(inodeTable.get(5)).thenReturn(fileInode);

            assertThrows(NotADirectoryException.class,
                    () -> pathResolver.resolvePath("subdir", 5));
        }

        @Test
        @DisplayName("throws FileNotFoundException when component not found")
        void throwsWhenComponentNotFound() {
            Inode dirInode = mock(Inode.class);
            when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
            when(inodeTable.get(5)).thenReturn(dirInode);

            Directory dir = mock(Directory.class);
            when(dir.getEntryByName("missing")).thenReturn(null);
            when(dataStore.get(5)).thenReturn(dir);

            assertThrows(FileNotFoundException.class,
                    () -> pathResolver.resolvePath("missing", 5));
        }
    }

    @Nested
    @DisplayName("ResolveOrThrow Tests")
    class ResolveOrThrowTests {

        @Test
        @DisplayName("returns inode when found")
        void returnsInodeWhenFound() {
            try {
                Inode inode = mock(Inode.class);
                when(inodeTable.get(0)).thenReturn(inode);

                Inode result = pathResolver.resolveOrThrow("/", 0);

                assertSame(inode, result);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("throws PathNotFoundException when path not found")
        void throwsWhenNotFound() {
            Inode dirInode = mock(Inode.class);
            when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
            when(inodeTable.get(0)).thenReturn(dirInode);

            Directory dir = mock(Directory.class);
            when(dir.getEntryByName("..")).thenReturn(null);
            when(dataStore.get(0)).thenReturn(dir);

            assertThrows(PathNotFoundException.class,
                    () -> pathResolver.resolveOrThrow("..", 0));
        }
    }
}
