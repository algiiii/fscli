package application;

import application.wildCards.WildCardExpander;
import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class WildCardExpanderTest {

    @Mock
    PathResolverService pathResolver;
    @Mock
    FileSystemContextInterface context;
    @Mock
    DataStoreInterface dataStore;
    @InjectMocks
    private WildCardExpander expander;

    //TODO da rivdere questo
    @Test
    void testExpand_NoWildcard_ReturnsToken() {
        String token = "file.txt";
        List<String> result = expander.expand(List.of(token));

        assertEquals(2, result.size());
        assertEquals("file.txt", result.get(0));
    }

    // Scenario: cerchiamo *.txt in /docs
    // Contenuto: a.txt, b.java, c.txt
    @Test
    void testExpand_Glob_MatchesFiles() {

        String rawPath = "/docs/*.txt";
        String parentPath = "/docs";
        String pattern = "*.txt";
        int cwd = 10;
        int parentInodeId = 50;

        // Mock PathResolver
        when(pathResolver.getParentPath(rawPath)).thenReturn(parentPath);
        when(pathResolver.getFileName(rawPath)).thenReturn(pattern);
        when(context.getCwd()).thenReturn(cwd);

        // Mock Inode Padre
        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentInodeId);
        when(parentInode.getType()).thenReturn(FSType.DIRECTORY);
        when(pathResolver.resolvePath(parentPath, cwd)).thenReturn(parentInode);

        // Mock Directory e Contenuto
        Directory dir = mock(Directory.class);
        when(dataStore.get(parentInodeId)).thenReturn(dir);

        // Simuliamo le entry della directory
        List<DirectoryEntry> entries = new ArrayList<>();
        entries.add(new DirectoryEntry(101, "a.txt"));
        entries.add(new DirectoryEntry(102, "b.java"));
        entries.add(new DirectoryEntry(103, "c.txt"));


        when(dir.getEntries()).thenReturn(entries);


        List<String> result = expander.expand(List.of(rawPath));


        assertEquals(2, result.size());
        assertTrue(result.contains("/docs/a.txt"));
        assertTrue(result.contains("/docs/c.txt"));

    }

    @Test
    void testExpand_NoMatches_ReturnsOriginalPattern() {
        String rawPath = "*.pdf";
        String parentPath = ".";
        String pattern = "*.pdf";
        int cwd = 10;
        int parentInodeId = 50;

        when(pathResolver.getParentPath(rawPath)).thenReturn(parentPath);
        when(pathResolver.getFileName(rawPath)).thenReturn(pattern);
        when(context.getCwd()).thenReturn(cwd);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentInodeId);
        when(parentInode.getType()).thenReturn(FSType.DIRECTORY);
        when(pathResolver.resolvePath(parentPath, cwd)).thenReturn(parentInode);

        Directory dir = mock(Directory.class);
        when(dataStore.get(parentInodeId)).thenReturn(dir);

        // Directory vuota o con file che non matchano
        List<DirectoryEntry> entries = new ArrayList<>();
        entries.add(new DirectoryEntry(101, "foto.jpg"));
        when(dir.getEntries()).thenReturn(entries);

        // Execute
        List<String> result = expander.expand(List.of(rawPath));

        // Verify: Se bash non trova match, restituisce il pattern letterale
        assertEquals(1, result.size());
        assertEquals("*.pdf", result.get(0));
    }
}
