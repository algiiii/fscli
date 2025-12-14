package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
import exceptions.PathNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateDirectoryTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @InjectMocks
    private CreateDirectory createDirectory;

    @Test
    void execute_ShouldCreateDirectory_WhenPathIsValid() throws FSException {
        String path = "/home/nuovaCartella";
        String parentPath = "/home";
        String newDirName = "nuovaCartella";

        int cwdId = 10;
        int parentInodeId = 5;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(newDirName);
        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentInodeId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDirMock = mock(Directory.class);
        when(dataStore.get(parentInodeId)).thenReturn(parentDirMock);

        when(parentDirMock.getEntryByName(newDirName)).thenReturn(null);

        createDirectory.execute(path);

        verify(inodeRepo).add(any(Inode.class));

        verify(dataStore).add(any(Integer.class), any(Directory.class));
        // eq serve per mockit in modo tale che primo = a newDirNAMe altro qualsiasi
        verify(parentDirMock).addNewEntry(eq(newDirName), any(Integer.class));
    }

    @Test
    void execute_ShouldThrowWrappedException_WhenParentPathNotFound() throws FSException {
        String path = "/percorso/errato/cartella";
        String parentPath = "/percorso/errato";
        int cwdId = 1;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn("cartella");
        when(context.getCwd()).thenReturn(cwdId);

        when(pathResolver.resolveOrThrow(parentPath, cwdId))
                .thenThrow(new PathNotFoundException("Genitore non trovato"));

        assertThrows(FSException.class, () -> createDirectory.execute(path));

        verify(inodeRepo, never()).add(any());
    }
}
