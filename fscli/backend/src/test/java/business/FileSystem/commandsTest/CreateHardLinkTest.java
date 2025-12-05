package business.FileSystem.commandsTest;

import business.FileSystem.commands.CreateHardLink;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateHardLinkTest {

    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;

    @Mock
    private Inode sourceInode;
    @Mock
    private Inode targetDirInode;
    @Mock
    private Directory targetDirectoryObject;

    @InjectMocks
    private CreateHardLink command;

    @Test
    void CreateHardLink_WhenInputsAreValid() {
        String sourcePath = "/home/file.txt";
        String destPath = "/home/backup";
        String targetFileName = "backup";
        int currentCwd = 1;
        int sourceId = 100;
        int targetDirId = 200;

        when(context.getCwd()).thenReturn(currentCwd);


        when(pathResolver.resolveOrThrow(sourcePath, currentCwd)).thenReturn(sourceInode);
        when(sourceInode.getType()).thenReturn(FSType.FILE);
        when(sourceInode.getId()).thenReturn(sourceId);


        when(pathResolver.getFileName(destPath)).thenReturn(targetFileName);
        when(pathResolver.resolveOrThrow(destPath, currentCwd)).thenReturn(targetDirInode);
        when(targetDirInode.getType()).thenReturn(FSType.DIRECTORY);
        when(targetDirInode.getId()).thenReturn(targetDirId);


        when(dataStore.get(targetDirId)).thenReturn(targetDirectoryObject);

        command.execute(sourcePath, destPath);


        // Verifico che venga aggiunta la entry nella directory target
        verify(targetDirectoryObject).addNewEntry(targetFileName, sourceId);

        // Verifica che il contatore dei link dell'inode sorgente venga incrementato
        verify(sourceInode).increaseLinkCount();
    }

    @Test
    void ThrowException_WhenSourceIsDirectory() {
        // Il source è una DIRECTORY (non permesso per hard link)
        String sourcePath = "/home/folder";
        String destPath = "/home/link";

        when(context.getCwd()).thenReturn(1);
        when(pathResolver.resolveOrThrow(sourcePath, 1)).thenReturn(sourceInode);


        when(sourceInode.getType()).thenReturn(FSType.DIRECTORY);

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(sourcePath, destPath));
        assertTrue(ex.getMessage().contains("Is a directory"));

        // Verify: Assicuriamoci che non vengano toccati altri servizi
        verifyNoInteractions(dataStore);
        verify(sourceInode, never()).increaseLinkCount();
    }

    @Test
    void ThrowException_SourceNotFound() {

        String sourcePath = "missing_file";
        String destPath = "dest";

        when(context.getCwd()).thenReturn(1);

        // Simuliamo il caso in cui resolveOrThrow ritorni null (o lanci eccezione, qui testiamo il check == null)
        when(pathResolver.resolveOrThrow(sourcePath, 1)).thenReturn(null);


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(sourcePath, destPath));
        assertTrue(ex.getMessage().contains("no such file or directory"));
    }

    @Test
    void ThrowException_TargetDoesNotExist() {

        String sourcePath = "file";
        String destPath = "invalid_dest";

        when(context.getCwd()).thenReturn(1);


        when(pathResolver.resolveOrThrow(sourcePath, 1)).thenReturn(sourceInode);
        when(sourceInode.getType()).thenReturn(FSType.FILE);

        // Target non esiste
        when(pathResolver.getParentPath(destPath)).thenReturn("parent"); // Chiamato ma non usato nel check
        when(pathResolver.getFileName(destPath)).thenReturn("filename");
        when(pathResolver.resolveOrThrow(destPath, 1)).thenReturn(null);

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(sourcePath, destPath));
        assertEquals("ln: target directory does not exist", ex.getMessage());
    }

    @Test
    void ThrowException_TargetIsNotDirectory() {

        String sourcePath = "file";
        String destPath = "existing_file";

        when(context.getCwd()).thenReturn(1);

        // Source valido
        when(pathResolver.resolveOrThrow(sourcePath, 1)).thenReturn(sourceInode);
        when(sourceInode.getType()).thenReturn(FSType.FILE);

        // Target esiste ma è un FILE
        when(pathResolver.resolveOrThrow(destPath, 1)).thenReturn(targetDirInode);
        when(targetDirInode.getType()).thenReturn(FSType.FILE);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(sourcePath, destPath));
        assertEquals("ln: target directory does not exist", ex.getMessage());
    }
}
