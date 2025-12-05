package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.ListContent;
import business.FileSystem.commands.ListContentInterface;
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

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ListContentTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;

    @Mock
    private Inode inodeMock;
    @Mock
    private Directory directoryMock;
    @Mock
    private DirectoryEntry entry1;
    @Mock
    private DirectoryEntry entry2;
    @InjectMocks
    private ListContent command;

    @Test
    void ReturnFileNames_WhenDirectoryIsPopulated() {

        String path = "/home";
        int cwd = 1;
        int inodeId = 10;

        when(context.getCwd()).thenReturn(cwd);


        when(pathResolver.resolveOrThrow(path, cwd)).thenReturn(inodeMock);
        when(inodeMock.getType()).thenReturn(FSType.DIRECTORY);
        when(inodeMock.getId()).thenReturn(inodeId);


        when(dataStore.get(inodeId)).thenReturn(directoryMock);

        when(entry1.name()).thenReturn("file1.txt");
        when(entry2.name()).thenReturn("folder2");
        when(directoryMock.getEntries()).thenReturn(List.of(entry1, entry2));

        // Act
        String result = command.execute(path);


        // Verifica la concatenazione: "file1.txt folder2 "
        assertEquals("file1.txt folder2 ", result);
    }

    @Test
    void ReturnEmptyString_WhenDirectoryIsEmpty() {
        // Arrange
        String path = "/empty";
        when(context.getCwd()).thenReturn(1);

        when(pathResolver.resolveOrThrow(path, 1)).thenReturn(inodeMock);
        when(inodeMock.getType()).thenReturn(FSType.DIRECTORY);
        when(inodeMock.getId()).thenReturn(10);
        when(dataStore.get(10)).thenReturn(directoryMock);

        // Directory vuota
        when(directoryMock.getEntries()).thenReturn(Collections.emptyList());

        // Act
        String result = command.execute(path);


        assertEquals("", result);
    }

    @Test
    void ThrowException_WhenPathIsNotDirectory() {

        String path = "/file";
        when(context.getCwd()).thenReturn(1);
        when(pathResolver.resolveOrThrow(path, 1)).thenReturn(inodeMock);

        // È un FILE, non una DIRECTORY
        when(inodeMock.getType()).thenReturn(FSType.FILE);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(path));
        assertEquals("ls: impossible do the ls, it's not a directory", ex.getMessage());

        verifyNoInteractions(dataStore);
    }

    @Test
    void execute_ShouldPropagateException_WhenPathDoesNotExist() {
        // Arrange
        String path = "/invalid";
        when(context.getCwd()).thenReturn(1);

        when(pathResolver.resolveOrThrow(path, 1))
                .thenThrow(new RuntimeException("Path not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> command.execute(path));
    }

}
