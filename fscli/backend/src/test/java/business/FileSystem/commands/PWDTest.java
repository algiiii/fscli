package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
import exceptions.NoSuchFileOrDirectory;
import exceptions.NotADirectoryException;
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
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;


    @Mock
    private InodeRepositoryInterface inodeRepo;
    @Mock
    private PathResolverService pathResolver;

    @InjectMocks
    private PWD pwdCommand;

    @Test
    void returnRootSlash_WhenRoot() throws FSException {
        int rootId = 0;

        when(context.getRootInode()).thenReturn(rootId);
        when(context.getCwd()).thenReturn(rootId);

        String result = pwdCommand.execute();

        assertEquals("/", result);
    }

    @Test
    void returnCorrectPath_WhenHasHierarchy() throws FSException {
        // Scenario: /home/user
        // root(0) -> home(1) -> user(2)
        int rootId = 0;
        int homeId = 1;
        int userId = 2;

        when(context.getRootInode()).thenReturn(rootId);
        when(context.getCwd()).thenReturn(userId);

        Directory userDir = mock(Directory.class);
        when(dataStore.get(userId)).thenReturn(userDir);

        when(userDir.getEntryByName("..")).thenReturn(new DirectoryEntry(homeId, ".."));

        when(dataStore.getNameByInodeId(userId)).thenReturn("user");

        Directory homeDir = mock(Directory.class);
        when(dataStore.get(homeId)).thenReturn(homeDir);

        when(homeDir.getEntryByName("..")).thenReturn(new DirectoryEntry(rootId, ".."));

        when(dataStore.getNameByInodeId(homeId)).thenReturn("home");

        String result = pwdCommand.execute();

        assertEquals("/home/user", result);
    }

    @Test
    void returnCorrectPath_WhenNested() throws FSException {
        // Scenario: /home/user
        // Root(0) -> home(1) -> user(2)
        int rootId = 0;
        int homeId = 1;
        int userId = 2;

        when(context.getRootInode()).thenReturn(rootId);
        when(context.getCwd()).thenReturn(userId);

        Directory userDir = mock(Directory.class);
        when(dataStore.get(userId)).thenReturn(userDir);
        when(userDir.getEntryByName("..")).thenReturn(new DirectoryEntry(homeId, ".."));
        when(dataStore.getNameByInodeId(userId)).thenReturn("user");

        Directory homeDir = mock(Directory.class);
        when(dataStore.get(homeId)).thenReturn(homeDir);
        when(homeDir.getEntryByName("..")).thenReturn(new DirectoryEntry(rootId, ".."));
        when(dataStore.getNameByInodeId(homeId)).thenReturn("home");
        String result = pwdCommand.execute();

        assertEquals("/home/user", result);
    }

    @Test
    void execute_ShouldThrowNoSuchFileOrDirectory_WhenDirectoryNotFoundInStore() {
        // Scenario: Inode presente nel contesto ma non nel DataStore (null)
        int rootId = 0;
        int missingId = 99;

        when(context.getRootInode()).thenReturn(rootId);
        when(context.getCwd()).thenReturn(missingId);

        when(dataStore.get(missingId)).thenReturn(null);

        NoSuchFileOrDirectory ex = assertThrows(NoSuchFileOrDirectory.class, () -> pwdCommand.execute());
        assertEquals("No parent directory", ex.getMessage());
    }

    @Test
    void throwException_MissingParentLink() {
        // Scenario: Directory corrotta, manca l'entry ".."
        int rootId = 0;
        int corruptedId = 5;

        when(context.getRootInode()).thenReturn(rootId);
        when(context.getCwd()).thenReturn(corruptedId);

        Directory corruptedDir = mock(Directory.class);
        when(dataStore.get(corruptedId)).thenReturn(corruptedDir);

        when(corruptedDir.getEntryByName("..")).thenReturn(null);

        NotADirectoryException ex = assertThrows(NotADirectoryException.class, () -> pwdCommand.execute());
        assertEquals("FATAL: entry is empty", ex.getMessage());
    }
}
