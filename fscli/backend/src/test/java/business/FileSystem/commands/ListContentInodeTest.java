package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import exceptions.FSException;
import exceptions.PathNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListContentInodeTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private ListContentInode listContentInode;

    @Test
    void returnNameAndId_WhenDirectory() throws FSException {

        String path = "/home";
        int cwdId = 10;
        int dirInodeId = 50;

        when(context.getCwd()).thenReturn(cwdId);

        Inode dirInode = mock(Inode.class);
        when(dirInode.getId()).thenReturn(dirInodeId);
        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(dirInode);

        Directory mockDir = mock(Directory.class);
        when(dataStore.get(dirInodeId)).thenReturn(mockDir);

        DirectoryEntry entryDot = new DirectoryEntry(50, ".");
        DirectoryEntry entryDotDot = new DirectoryEntry(5, "..");
        DirectoryEntry entryFile1 = new DirectoryEntry(101, "file1.txt");
        DirectoryEntry entryFile2 = new DirectoryEntry(102, "image.png");

        List<DirectoryEntry> entries = Arrays.asList(entryDot, entryDotDot, entryFile1, entryFile2);
        when(mockDir.getEntries()).thenReturn(entries);
        String result = listContentInode.execute(path);

        assertFalse(result.contains(". 50"));
        assertFalse(result.contains(".. 5"));

        assertTrue(result.contains("file1.txt 101"));
        assertTrue(result.contains("image.png 102"));
    }

    @Test
    void returnEmptyString_DirectoryIsEmpty() throws FSException {

        String path = "/empty";
        int cwdId = 10;
        int dirInodeId = 60;

        when(context.getCwd()).thenReturn(cwdId);

        Inode dirInode = mock(Inode.class);
        when(dirInode.getId()).thenReturn(dirInodeId);
        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(dirInode);

        Directory mockDir = mock(Directory.class);
        when(dataStore.get(dirInodeId)).thenReturn(mockDir);


        List<DirectoryEntry> entries = Arrays.asList(
                new DirectoryEntry(60, "."),
                new DirectoryEntry(10, "..")
        );
        when(mockDir.getEntries()).thenReturn(entries);


        String result = listContentInode.execute(path);


        assertEquals("", result);
    }

    @Test
    void execute_ShouldThrowException_WhenPathNotFound() throws FSException {

        String path = "/invalid";
        int cwdId = 1;

        when(context.getCwd()).thenReturn(cwdId);
        when(pathResolver.resolveOrThrow(path, cwdId))
                .thenThrow(new PathNotFoundException("Path not found"));


        assertThrows(FSException.class, () -> listContentInode.execute(path));
    }

}
