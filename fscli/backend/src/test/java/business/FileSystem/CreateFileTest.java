package business.FileSystem;

import business.FileSystem.commands.CreateDirectory;
import business.FileSystem.commands.CreateFile;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.File;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.configuration.IMockitoConfiguration;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateFileTest {
    @Mock
    InodeRepositoryInterface inodeRepo;
    @Mock
    DataStoreInterface dataStore;
    @Mock
    PathResolverService pathResolver;
    @Mock
    FileSystemContextInterface context;
    @InjectMocks
    private CreateFile command;

    @BeforeEach
    void setUp() {

    }

    @Test
    void testFileCreation() {
        String fullPath = "/docs/tasi.txt";
        String parentPath = "/docs";
        String fileName = "tasi.txt";
        String[] splitName = {"tasi", "txt"};
        int cwdId = 10;
        int parentId = 99;
        //dico a path resolver cosa risolvere in base a cioè che mi serve, quando creo file, darà questo inode etc.
        when(pathResolver.getParentPath(fullPath)).thenReturn(parentPath);
        when(pathResolver.getFileName(fullPath)).thenReturn(fileName);
        when(pathResolver.splitFileName(fileName)).thenReturn(splitName);
        //dico cosa deve rispondere context
        when(context.getCwd()).thenReturn(cwdId);
        //qui simulo l'inode del padre
        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(parentInode.getType()).thenReturn(FSType.DIRECTORY);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        //simulo l'oggetto reale del padre
        Directory parentDirectoryObj = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDirectoryObj);
        //eseguo il comando della classe SUT
        command.execute(fullPath);

        //catturo l'inode che viene creato, in modo, uso questa tecnica
        ArgumentCaptor<Inode> inodeCaptor = ArgumentCaptor.forClass(Inode.class);
        verify(inodeRepo).add(inodeCaptor.capture());
        Inode capturedInode = inodeCaptor.getValue();

        assertNotNull(capturedInode);
        assertEquals(FSType.FILE, capturedInode.getType());

        //catturo il file creato
        ArgumentCaptor<File> fileCaptor = ArgumentCaptor.forClass(File.class);
        verify(dataStore).add(eq(capturedInode.getId()), fileCaptor.capture());

        File capturedFile = fileCaptor.getValue();
        verify(parentDirectoryObj).addNewEntry(eq(fileName), eq(capturedInode.getId()));

    }


    @Test
    void testCreateFile_Failure_ParentNotDirectory() {
        String path = "/home/fileSbagliato.txt";
        int cwdId = 10;

        // --- Mocking ---
        when(pathResolver.getParentPath(path)).thenReturn("/home");
        when(pathResolver.getFileName(path)).thenReturn("fileSbagliato.txt");
        when(context.getCwd()).thenReturn(cwdId);

        Inode notADirInode = mock(Inode.class);
        when(notADirInode.getType()).thenReturn(FSType.FILE); // <--- Questo causerà l'eccezione

        when(pathResolver.resolveOrThrow("/home", cwdId)).thenReturn(notADirInode);

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            command.execute(path);
        });

        assertEquals("touch: stai cercando di creare un file in una non directory", exception.getMessage());

        verify(inodeRepo, never()).add(any());
        verify(dataStore, never()).add(anyInt(), any());
    }
}
