package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListContentTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private ListContent listContent;

    @Test
    void ls_ShouldReturnContent_WhenPathIsDirectory() throws FSException {
        String path = "/home/docs";
        int cwdId = 10;
        int dirInodeId = 20;

        when(context.getCwd()).thenReturn(cwdId);

        Inode dirInode = mock(Inode.class);
        when(dirInode.getType()).thenReturn(FSType.DIRECTORY);
        when(dirInode.getId()).thenReturn(dirInodeId);

        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(dirInode);

        Directory mockDir = mock(Directory.class);
        when(dataStore.get(dirInodeId)).thenReturn(mockDir);

        DirectoryEntry entryDot = mock(DirectoryEntry.class);
        when(entryDot.name()).thenReturn(".");

        DirectoryEntry entryDotDot = mock(DirectoryEntry.class);
        when(entryDotDot.name()).thenReturn("..");

        DirectoryEntry entryFile1 = mock(DirectoryEntry.class);
        when(entryFile1.name()).thenReturn("file1.txt");

        DirectoryEntry entryFile2 = mock(DirectoryEntry.class);
        when(entryFile2.name()).thenReturn("image.png");

        List<DirectoryEntry> entries = Arrays.asList(entryDot, entryDotDot, entryFile1, entryFile2);
        when(mockDir.getEntries()).thenReturn(entries);

        String result = listContent.execute(path);

        assertEquals("file1.txt image.png", result);
    }

    @Test
    void ls_ShouldReturnName_WhenPathIsFile() throws FSException {
        String path = "/home/file.txt";
        String fileName = "file.txt";
        int cwdId = 10;

        when(context.getCwd()).thenReturn(cwdId);
        when(pathResolver.getFileName(path)).thenReturn(fileName);

        Inode fileInode = mock(Inode.class);
        when(fileInode.getType()).thenReturn(FSType.FILE);

        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(fileInode);

        String result = listContent.execute(path);

        assertEquals("file.txt", result);
    }

    @Test
    void ls_ShouldThrowException_WhenPathNotFound() throws FSException {
        String path = "/invalid";
        int cwdId = 1;

        when(context.getCwd()).thenReturn(cwdId);

        when(pathResolver.resolveOrThrow(path, cwdId))
                .thenThrow(new PathNotFoundException("Path not found"));

        assertThrows(FSException.class, () -> listContent.execute(path));
    }

}
