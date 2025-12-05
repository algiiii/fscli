package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.PWD;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSObject;
import business.commands.commandpool.TouchCommand;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;


import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PWDTest {
    @Mock
    private InodeRepositoryInterface inodeRepo;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private Directory dirMock;
    @Mock
    private Directory parentDirMock;
    @Mock
    private DirectoryEntry parentEntryMock;
    @Mock
    private DirectoryEntry grandParentEntryMock;

    @InjectMocks
    private PWD command;

    private final int ROOT_ID = 0;

    @Test
    void testAreInRoute() {
        when(context.getCwd()).thenReturn(ROOT_ID);
        when(context.getRootInode()).thenReturn(ROOT_ID);
        String result = command.execute();
        assertEquals("/", result);
    }

    @Test
    void returnFullPath_whenNested() {

        int homeId = 10;
        int userId = 20;


        when(context.getRootInode()).thenReturn(ROOT_ID);
        when(context.getCwd()).thenReturn(userId);

        Directory userDir = mock(Directory.class);
        DirectoryEntry dotDotToHome = mock(DirectoryEntry.class);

        when(dataStore.get(userId)).thenReturn(userDir);

        when(userDir.getEntryByName("..")).thenReturn(dotDotToHome);
        when(dotDotToHome.inodeId()).thenReturn(homeId);
        when(dataStore.getNameByInodeId(userId)).thenReturn("user");

        Directory homeDir = mock(Directory.class);
        DirectoryEntry dotDotToRoot = mock(DirectoryEntry.class);

        when(dataStore.get(homeId)).thenReturn(homeDir);

        when(homeDir.getEntryByName("..")).thenReturn(dotDotToRoot);
        when(dotDotToRoot.inodeId()).thenReturn(ROOT_ID);
        when(dataStore.getNameByInodeId(homeId)).thenReturn("home");

        String result = command.execute();

        assertEquals("/home/user", result);
    }

    @Test
    void execute_ShouldThrowException_WhenOrphanInode() {
        // Scenario: L'inode corrente non esiste nel DataStore
        int brokenId = 99;

        when(context.getRootInode()).thenReturn(ROOT_ID);
        when(context.getCwd()).thenReturn(brokenId);

        when(dataStore.get(brokenId)).thenReturn(null);

        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute());
        assertTrue(ex.getMessage().contains("Inode orfano"));
    }

    @Test
    void ThrowException_WhenMissingParent() {
        // Scenario: directory esiste ma non ha ".."
        int corruptedId = 50;

        when(context.getRootInode()).thenReturn(ROOT_ID);
        when(context.getCwd()).thenReturn(corruptedId);
        when(dataStore.get(corruptedId)).thenReturn(dirMock);


        when(dirMock.getEntryByName("..")).thenReturn(null);


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute());
        assertTrue(ex.getMessage().contains("Corruzione FS: Manca entry '..'"));
    }

    @Test
    void ThrowException_WhenNameNotBeResolved() {
        // Scenario: Directory valida, parent valido, ma il nome non viene trovato
        int nodeId = 50;
        int parentId = ROOT_ID;

        when(context.getRootInode()).thenReturn(ROOT_ID);
        when(context.getCwd()).thenReturn(nodeId);

        when(dataStore.get(nodeId)).thenReturn(dirMock);
        when(dirMock.getEntryByName("..")).thenReturn(parentEntryMock);
        when(parentEntryMock.inodeId()).thenReturn(parentId);


        when(dataStore.getNameByInodeId(nodeId)).thenReturn(null);


        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute());
        assertEquals("Errore: Impossibile trovare il nome della directory nell'inode padre", ex.getMessage());
    }
}
