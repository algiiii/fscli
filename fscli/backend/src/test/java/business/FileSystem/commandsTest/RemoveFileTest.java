package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.RemoveFile;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RemoveFileTest {

    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStore dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @Mock
    private Inode fileInode;
    @Mock
    private Inode parentInode;
    @Mock
    private Directory parentDirectory;

    @InjectMocks
    private RemoveFile command;

    private final int CWD = 1;
    private final int FILE_ID = 50;
    private final int PARENT_ID = 10;

    @Test
    void execute_ShouldRemoveFile_WhenPathIsValidFile() {
     
        String path = "/home/docs/file.txt";
        String parentPath = "/home/docs";
        String fileName = "file.txt";

        when(context.getCwd()).thenReturn(CWD);

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(fileName);

        when(pathResolver.resolveOrThrow(path, CWD)).thenReturn(fileInode);
        when(fileInode.getType()).thenReturn(FSType.FILE);
        when(fileInode.getId()).thenReturn(FILE_ID);

        when(pathResolver.resolveOrThrow(parentPath, CWD)).thenReturn(parentInode);
        when(parentInode.getId()).thenReturn(PARENT_ID);
        when(dataStore.get(PARENT_ID)).thenReturn(parentDirectory);


        command.execute(path);

        // Verifica rimozione dai repository globali
        verify(inodeRepo).remove(FILE_ID);
        verify(dataStore).remove(FILE_ID);

        // Verifica rimozione entry dalla directory padre
        verify(parentDirectory).removeEntry(fileName);
    }

    @Test
    void ThrowException_WhenPathIsDot() {

        String path = ".";


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(path));
        assertEquals("invalid argouments", ex.getMessage());

        // Nessuna interazione con i servizi
        verifyNoInteractions(pathResolver);
        verifyNoInteractions(inodeRepo);
        verifyNoInteractions(dataStore);
    }

    @Test
    void ThrowException_WhenPathIsNotFile() {
        String path = "/home/folder";

        when(context.getCwd()).thenReturn(CWD);

        when(pathResolver.getParentPath(path)).thenReturn("/home");
        when(pathResolver.getFileName(path)).thenReturn("folder");

        when(pathResolver.resolveOrThrow(path, CWD)).thenReturn(fileInode);
        when(fileInode.getType()).thenReturn(FSType.DIRECTORY);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(path));
        assertTrue(ex.getMessage().contains("non è un file"));

        // Assicuriamoci che nulla venga rimosso
        verify(inodeRepo, never()).remove(anyInt());
        verify(dataStore, never()).remove(anyInt());
    }

    @Test
    void ThrowException_WhenFileDoesntExist() {

        String path = "/missing/file";

        when(context.getCwd()).thenReturn(CWD);
        when(pathResolver.getParentPath(path)).thenReturn("/missing");
        when(pathResolver.getFileName(path)).thenReturn("file");

        // Simuliamo che resolveOrThrow lanci eccezione se il file non esiste
        when(pathResolver.resolveOrThrow(path, CWD))
                .thenThrow(new RuntimeException("Path not found"));


        assertThrows(RuntimeException.class, () -> command.execute(path));

        //verifico sicurezza, niente viene rimosso, come sopra
        verify(inodeRepo, never()).remove(anyInt());
        verify(dataStore, never()).remove(anyInt());
    }
}