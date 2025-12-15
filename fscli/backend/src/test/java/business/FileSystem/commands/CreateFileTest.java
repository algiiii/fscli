package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.File;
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
public class CreateFileTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @InjectMocks
    private CreateFile createFile;

    @Test
    void CreateFile_WhenPathIsValid() throws FSException {
        // Arrange
        String path = "/home/documento.txt";
        String parentPath = "/home";
        String fileName = "documento.txt";
        String nameWithoutExt = "documento";
        String ext = "txt";

        int cwdId = 10;
        int parentInodeId = 5;


        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(fileName);
        when(pathResolver.splitFileName(fileName)).thenReturn(new String[]{nameWithoutExt, ext});

        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentInodeId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDirMock = mock(Directory.class);
        when(dataStore.get(parentInodeId)).thenReturn(parentDirMock);

        when(parentDirMock.getEntryByName(fileName)).thenReturn(null);

        createFile.execute(path);

        verify(inodeRepo).add(any(Inode.class));

        verify(dataStore).add(any(Integer.class), any(File.class));

        verify(parentDirMock).addNewEntry(eq(fileName), any(Integer.class));
    }

    @Test
    void throwException_WhenParentDoesntExist() throws FSException {
        String path = "/cartella_inesistente/file.txt";
        String parentPath = "/cartella_inesistente";
        int cwdId = 1;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn("file.txt");
        when(context.getCwd()).thenReturn(cwdId);

        when(pathResolver.resolveOrThrow(parentPath, cwdId))
                .thenThrow(new PathNotFoundException("Directory non trovata"));

        assertThrows(FSException.class, () -> createFile.execute(path));

        verify(inodeRepo, never()).add(any());
    }
}
