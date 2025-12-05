package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.ChangeDirectory;
import business.FileSystem.commands.ChangeDirectoryInterface;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ChangeDirectoryTest {

    @Mock
    private PathResolverService pathResolver; // Interfaccia dal package 'model'

    @Mock
    private FileSystemContextInterface context; // Interfaccia dal package 'core'

    @Mock
    private Inode mockInode; // Mock del risultato della risoluzione

    @InjectMocks
    private ChangeDirectory command; // La classe che contiene il metodo execute

    @Test
    void execute_ShouldChangeDirectory_WhenPathIsDirectory() {
        // Arrange
        String path = "folder";
        int currentCwdId = 1;
        int targetInodeId = 10;

        // Configurazione mock: contesto attuale
        when(context.getCwd()).thenReturn(currentCwdId);

        // Configurazione mock: risoluzione path
        when(pathResolver.resolveOrThrow(path, currentCwdId)).thenReturn(mockInode);

        // Configurazione mock: l'inode risolto è una DIRECTORY
        when(mockInode.getType()).thenReturn(FSType.DIRECTORY);
        when(mockInode.getId()).thenReturn(targetInodeId);


        command.execute(path);

        // Assert
        // Verifica che il CWD sia stato aggiornato con l'ID della nuova directory
        verify(context).setCwd(targetInodeId);
    }

    @Test
    void execute_ShouldThrowException_WhenPathIsNotDirectory() {
        // Arrange
        String path = "textfile.txt";
        int currentCwdId = 1;

        when(context.getCwd()).thenReturn(currentCwdId);
        when(pathResolver.resolveOrThrow(path, currentCwdId)).thenReturn(mockInode);

        // Configurazione mock: l'inode risolto è un FILE (non directory)
        when(mockInode.getType()).thenReturn(FSType.FILE);

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            command.execute(path);
        });

        assertEquals("cd: non è una directory: " + path, exception.getMessage());

        verify(context, never()).setCwd(anyInt());
    }

    @Test
    void execute_ShouldPropagateException_WhenPathDoesNotExist() {
        // Arrange
        String invalidPath = "non_existent";
        int currentCwdId = 1;

        when(context.getCwd()).thenReturn(currentCwdId);


        when(pathResolver.resolveOrThrow(invalidPath, currentCwdId))
                .thenThrow(new RuntimeException("Path not found"));

        assertThrows(RuntimeException.class, () -> {
            command.execute(invalidPath);
        });

        // Verifica che non avvengano interazioni successive
        verifyNoInteractions(mockInode); // Non arriviamo nemmeno a controllare il tipo
        verify(context, never()).setCwd(anyInt());
    }
}