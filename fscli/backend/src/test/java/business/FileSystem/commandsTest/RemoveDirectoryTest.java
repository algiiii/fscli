package business.FileSystem.commandsTest;

import business.FileSystem.commands.RemoveDirectory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import dataaccess.fileSystem.DataStoreInterface;
import business.FileSystem.PathResolverService;

import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RemoveDirectoryTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @Mock
    private Inode parentInode;
    @Mock
    private Inode targetInode;
    @Mock
    private Directory parentDirectory;
    @Mock
    private DirectoryEntry targetEntry;
    @InjectMocks
    private RemoveDirectory command;

    private final int CWD_ID = 1;
    private final int PARENT_ID = 10;
    private final int TARGET_ID = 20;

    //helper comune per configurare la parte padre
    private void setupParent(String fullPath, String parentPath, String dirName) {
        when(pathResolver.getParentPath(fullPath)).thenReturn(parentPath);
        when(pathResolver.getFileName(fullPath)).thenReturn(dirName);
        when(context.getCwd()).thenReturn(CWD_ID);

        // Risoluzione parent Inode
        when(pathResolver.resolveOrThrow(parentPath, CWD_ID)).thenReturn(parentInode);
        when(parentInode.getId()).thenReturn(PARENT_ID);

        // Recupero oggetto Directory padre
        when(dataStore.get(PARENT_ID)).thenReturn(parentDirectory);
    }

    @Test
    void removeDirectory_whenValid() {

        String fullPath = "/home/folderToRemove";
        String parentPath = "/home";
        String dirName = "folderToRemove";

        setupParent(fullPath, parentPath, dirName);

        //  Il parent trova la entry
        when(parentDirectory.getEntryByName(dirName)).thenReturn(targetEntry);
        when(targetEntry.inodeId()).thenReturn(TARGET_ID);

        // Recupero Inode target dal Repo
        when(inodeRepo.get(TARGET_ID)).thenReturn(targetInode);
        when(targetInode.getType()).thenReturn(FSType.DIRECTORY);
        when(targetInode.getId()).thenReturn(TARGET_ID);


        command.execute(fullPath);


        // Verifica rimozione dal DataStore e InodeRepo usando l'ID corretto
        verify(dataStore).remove(TARGET_ID);
        verify(inodeRepo).remove(TARGET_ID);

        // Verifica rimozione entry dalla directory padre
        verify(parentDirectory).removeEntry(dirName);
    }


    @Test
    void execute_ShouldThrowException_WhenDirectoryNotFoundInParent() {
        // Arrange
        String fullPath = "/home/missingFolder";
        String dirName = "missingFolder";

        setupParent(fullPath, "/home", dirName);

        // La directory padre esiste, ma non contiene la entry cercata
        when(parentDirectory.getEntryByName(dirName)).thenReturn(null);

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(fullPath));
        assertEquals("Directory non trovata: " + dirName, ex.getMessage());

        // Verify: nessuna cancellazione deve avvenire
        verify(dataStore, never()).remove(anyInt());
        verify(inodeRepo, never()).remove(anyInt());
    }

    @Test
    void throwException_whenRemoveCWD() {

        String fullPath = "/home/current";
        String dirName = "current";

        setupParent(fullPath, "/home", dirName);

        when(parentDirectory.getEntryByName(dirName)).thenReturn(targetEntry);

        // L'ID della directory target coincide con il CWD
        when(targetEntry.inodeId()).thenReturn(CWD_ID);


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(fullPath));

        verify(inodeRepo, never()).remove(anyInt());
    }

    @Test
    void throwException_whenIsFileNotDirectory() {

        String fullPath = "/home/file.txt";
        String dirName = "file.txt";

        setupParent(fullPath, "/home", dirName);

        when(parentDirectory.getEntryByName(dirName)).thenReturn(targetEntry);
        when(targetEntry.inodeId()).thenReturn(TARGET_ID);

        // recupero l'inode, ma è di tipo FILE
        when(inodeRepo.get(TARGET_ID)).thenReturn(targetInode);
        when(targetInode.getType()).thenReturn(FSType.FILE);


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(fullPath));
        assertEquals("Il path specificato non è una directory", ex.getMessage());

        // Verify
        verify(dataStore, never()).remove(anyInt());
    }
}
