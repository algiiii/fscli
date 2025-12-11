package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.CreateDirectory;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;

import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateDirectoryTest {
    @Mock
    InodeRepositoryInterface inodeRepo;
    @Mock
    DataStoreInterface dataStore;
    @Mock
    PathResolverService pathResolver;
    @Mock
    FileSystemContextInterface context;
    @Mock
    private Inode parentInodeMock;
    @Mock
    private Directory parentDirectoryObjectMock;
    @InjectMocks
    private CreateDirectory command;

    @Captor
    private ArgumentCaptor<Inode> inodeCaptor;
    @Captor
    private ArgumentCaptor<Directory> directoryCaptor;

    @BeforeEach
    void setUp() {

    }

    @Test
    void CreateDirectory_WhenParentIsValid() {
        // Arrange
        String inputPath = "/home/newFolder";
        String parentPath = "/home";
        String newDirName = "newFolder";
        int currentCwd = 1;
        int parentId = 10;

        //  Mock Context e Resolver
        when(context.getCwd()).thenReturn(currentCwd);
        when(pathResolver.getParentPath(inputPath)).thenReturn(parentPath);
        when(pathResolver.getFileName(inputPath)).thenReturn(newDirName);

        //  Mock risoluzione Parent Inode
        when(pathResolver.resolveOrThrow(parentPath, currentCwd)).thenReturn(parentInodeMock);
        when(parentInodeMock.getType()).thenReturn(FSType.DIRECTORY);
        when(parentInodeMock.getId()).thenReturn(parentId);


        when(dataStore.get(parentId)).thenReturn(parentDirectoryObjectMock);

        command.execute(inputPath);

        //  Verifica creazione e salvataggio Inode
        verify(inodeRepo).add(inodeCaptor.capture());
        Inode createdInode = inodeCaptor.getValue();
        assertEquals(FSType.DIRECTORY, createdInode.getType(), "Il nuovo Inode deve essere di tipo DIRECTORY");

        //  Verifica creazione e salvataggio oggetto Directory
        verify(dataStore).add(eq(createdInode.getId()), directoryCaptor.capture());
        Directory createdDirectory = directoryCaptor.getValue();


        //  Verifica aggiornamento Parent Directory
        verify(parentDirectoryObjectMock).addNewEntry(eq(newDirName), eq(createdInode.getId()));
    }

    @Test
    void ThrowException_WhenParentIsNotDirectory() {
        // Arrange
        String inputPath = "/files/newFolder";
        String parentPath = "/files";

        when(context.getCwd()).thenReturn(1);
        when(pathResolver.getParentPath(inputPath)).thenReturn(parentPath);
        when(pathResolver.resolveOrThrow(parentPath, 1)).thenReturn(parentInodeMock);

        // Simuliamo che il parent sia un FILE
        when(parentInodeMock.getType()).thenReturn(FSType.FILE);

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(inputPath));
        assertEquals("mkdir: stai cercando di creare un directory in una non directory", ex.getMessage());

        // Verify: Assicuriamoci che nulla venga salvato
        verify(inodeRepo, never()).add(any());
        verify(dataStore, never()).add(anyInt(), any());
    }

    @Test
    void PropagateException_WhenParentPathDoesNotExist() {
        // Arrange
        String inputPath = "/invalid/newFolder";
        String parentPath = "/invalid";

        when(context.getCwd()).thenReturn(1);
        when(pathResolver.getParentPath(inputPath)).thenReturn(parentPath);

        // Il resolver lancia eccezione se il parent non esiste
        when(pathResolver.resolveOrThrow(parentPath, 1))
                .thenThrow(new RuntimeException("Path not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> command.execute(inputPath));

        // Verify side effects
        verifyNoInteractions(inodeRepo);
        verifyNoInteractions(dataStore);
    }
}
