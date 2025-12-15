package application;

import application.wildCards.WildCardExpander;
import business.FileSystem.DirectoryInspectorInterface;
import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import exceptions.FSException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("WildCardExpander Tests")
class WildCardExpanderTest {

    @Mock
    private PathResolverService pathResolver;

    @Mock
    private FileSystemContextInterface context;

    @Mock
    private DirectoryInspectorInterface directoryInspector;

    @InjectMocks
    private WildCardExpander expander;

    @Nested
    @DisplayName("Non-Wildcard Token Tests")
    class NonWildcardTokenTests {

        @Test
        @DisplayName("returns token as-is when no wildcard")
        void returnsTokenAsIs() {
            try {
                List<String> result = expander.expand(List.of("file.txt"));

                assertEquals(1, result.size());
                assertEquals("file.txt", result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns all tokens as-is when no wildcards")
        void returnsAllTokensAsIs() {
            try {
                List<String> result = expander.expand(Arrays.asList("cmd", "arg1", "arg2"));

                assertEquals(3, result.size());
                assertEquals("cmd", result.get(0));
                assertEquals("arg1", result.get(1));
                assertEquals("arg2", result.get(2));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("handles empty token list")
        void handlesEmptyList() {
            try {
                List<String> result = expander.expand(Collections.emptyList());

                assertTrue(result.isEmpty());
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("preserves paths without wildcards")
        void preservesPathsWithoutWildcards() {
            try {
                List<String> result = expander.expand(List.of("/home/user/file.txt"));

                assertEquals(1, result.size());
                assertEquals("/home/user/file.txt", result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("handles single token")
        void handlesSingleToken() {
            try {
                List<String> result = expander.expand(List.of("ls"));

                assertEquals(1, result.size());
                assertEquals("ls", result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Wildcard Detection Tests")
    class WildcardDetectionTests {

        @Test
        @DisplayName("detects asterisk as wildcard and processes")
        void detectsAsterisk() {
            try {
                // Setup mocks for wildcard expansion
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath("*.txt")).thenReturn(".");
                when(pathResolver.getFileName("*.txt")).thenReturn("*.txt");

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath(".", 1)).thenReturn(dirInode);

                when(directoryInspector.getFileName(".")).thenReturn(Arrays.asList("file.txt", "other.doc"));

                List<String> result = expander.expand(List.of("*.txt"));

                assertNotNull(result);
                assertTrue(result.size() >= 1);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("handles pattern with no matches returning original")
        void handlesNoMatches() {
            try {
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath("*.xyz")).thenReturn(".");
                when(pathResolver.getFileName("*.xyz")).thenReturn("*.xyz");

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath(".", 1)).thenReturn(dirInode);

                when(directoryInspector.getFileName(".")).thenReturn(Arrays.asList("file.txt"));

                List<String> result = expander.expand(List.of("*.xyz"));

                assertEquals(1, result.size());
                assertEquals("*.xyz", result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Glob Expansion Tests")
    class GlobExpansionTests {

        @Test
        @DisplayName("expands glob pattern to matching files")
        void expandsGlobPattern() {
            try {
                String pattern = "/docs/*.txt";
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath(pattern)).thenReturn("/docs");
                when(pathResolver.getFileName(pattern)).thenReturn("*.txt");

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath("/docs", 1)).thenReturn(dirInode);

                when(directoryInspector.getFileName("/docs")).thenReturn(Arrays.asList("readme.txt", "notes.txt", "image.png"));

                List<String> result = expander.expand(List.of(pattern));

                assertEquals(2, result.size());
                assertTrue(result.contains("/docs/readme.txt"));
                assertTrue(result.contains("/docs/notes.txt"));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("handles root directory patterns")
        void handlesRootDirectoryPatterns() {
            try {
                String pattern = "/*.txt";
                when(context.getCwd()).thenReturn(0);
                when(pathResolver.getParentPath(pattern)).thenReturn("/");
                when(pathResolver.getFileName(pattern)).thenReturn("*.txt");

                Inode rootInode = mock(Inode.class);
                when(rootInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath("/", 0)).thenReturn(rootInode);

                when(directoryInspector.getFileName("/")).thenReturn(Arrays.asList("file.txt"));

                List<String> result = expander.expand(List.of(pattern));

                assertTrue(result.size() >= 1);
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("skips dot and dotdot entries")
        void skipsDotAndDotdot() {
            try {
                String pattern = "/*";
                when(context.getCwd()).thenReturn(0);
                when(pathResolver.getParentPath(pattern)).thenReturn("/");
                when(pathResolver.getFileName(pattern)).thenReturn("*");

                Inode rootInode = mock(Inode.class);
                when(rootInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath("/", 0)).thenReturn(rootInode);

                when(directoryInspector.getFileName("/")).thenReturn(Arrays.asList(".", "..", "home", "etc"));

                List<String> result = expander.expand(List.of(pattern));

                assertFalse(result.contains("/."));
                assertFalse(result.contains("/.."));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Directory Resolution Tests")
    class DirectoryResolutionTests {

        @Test
        @DisplayName("returns original pattern when parent is not directory")
        void returnsOriginalWhenNotDirectory() {
            try {
                String pattern = "/file.txt/*.txt";
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath(pattern)).thenReturn("/file.txt");
                when(pathResolver.getFileName(pattern)).thenReturn("*.txt");

                Inode fileInode = mock(Inode.class);
                when(fileInode.getType()).thenReturn(FSType.FILE);
                when(pathResolver.resolvePath("/file.txt", 1)).thenReturn(fileInode);

                List<String> result = expander.expand(List.of(pattern));

                assertEquals(1, result.size());
                assertEquals(pattern, result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }

        @Test
        @DisplayName("returns original pattern when parent is null")
        void returnsOriginalWhenParentNull() {
            try {
                String pattern = "/nonexistent/*.txt";
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath(pattern)).thenReturn("/nonexistent");
                when(pathResolver.getFileName(pattern)).thenReturn("*.txt");
                when(pathResolver.resolvePath("/nonexistent", 1)).thenReturn(null);

                List<String> result = expander.expand(List.of(pattern));

                assertEquals(1, result.size());
                assertEquals(pattern, result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Mixed Tokens Tests")
    class MixedTokensTests {

        @Test
        @DisplayName("processes command followed by wildcard")
        void processesCommandFollowedByWildcard() {
            try {
                when(context.getCwd()).thenReturn(1);
                when(pathResolver.getParentPath("*.txt")).thenReturn(".");
                when(pathResolver.getFileName("*.txt")).thenReturn("*.txt");

                Inode dirInode = mock(Inode.class);
                when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
                when(pathResolver.resolvePath(".", 1)).thenReturn(dirInode);

                when(directoryInspector.getFileName(".")).thenReturn(Arrays.asList("file.txt"));

                List<String> result = expander.expand(Arrays.asList("ls", "*.txt"));

                assertTrue(result.size() >= 2);
                assertEquals("ls", result.get(0));
            } catch (FSException e) {
                fail("Should not throw: " + e.getMessage());
            }
        }
    }
}
