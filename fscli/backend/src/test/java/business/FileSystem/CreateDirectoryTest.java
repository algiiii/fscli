package business.FileSystem;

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
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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
    @InjectMocks
    private CreateDirectory command;

    @BeforeEach
    void setUp() {

    }

    @Test
    void testCreateDirectory() {
        //variabili che mi aspetto di trovare.
        String path = "nuovaCartella";
        int cwdId = 10;
        int parentId = 50;

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(parentInode.getType()).thenReturn(FSType.DIRECTORY);
        Directory parentDirectoryObj = mock(Directory.class);
        when(pathResolver.getParentPath(path)).thenReturn(".");
        when(pathResolver.getFileName(path)).thenReturn("nuovaCartella");
        when(context.getCwd()).thenReturn(cwdId);
        when(pathResolver.resolveOrThrow(".", cwdId)).thenReturn(parentInode);

        when(dataStore.get(parentId)).thenReturn(parentDirectoryObj);


        command.execute(path);
        ArgumentCaptor<Inode> inodeCaptor = ArgumentCaptor.forClass(Inode.class);
        verify(inodeRepo).add(inodeCaptor.capture());
        Inode capturedInode = inodeCaptor.getValue();

        // Verifichiamo che sia corretto
        assertNotNull(capturedInode);
        assertEquals(FSType.DIRECTORY, capturedInode.getType());

        ArgumentCaptor<Directory> dirCaptor = ArgumentCaptor.forClass(Directory.class);
        verify(dataStore).add(eq(capturedInode.getId()), dirCaptor.capture());

        Directory capturedDir = dirCaptor.getValue();
        assertNotNull(capturedDir.getEntryByName("."));
        assertNotNull(capturedDir.getEntryByName(".."));

        verify(parentDirectoryObj).addNewEntry(eq("nuovaCartella"), eq(capturedInode.getId()));
    }
}
