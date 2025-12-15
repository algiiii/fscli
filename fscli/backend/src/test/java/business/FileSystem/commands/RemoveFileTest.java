package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
import exceptions.NotAFileException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RemoveFileTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @InjectMocks
    private RemoveFile removeFile;

    @Test
    void removeFile_WhenValid() throws FSException {
        // Arrange
        String path = "/home/file.txt";
        String parentPath = "/home";
        String fileName = "file.txt";

        int cwdId = 10;
        int fileId = 100;
        int parentId = 5;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(fileName);
        when(context.getCwd()).thenReturn(cwdId);

        Inode fileInode = mock(Inode.class);
        when(fileInode.getId()).thenReturn(fileId);
        when(fileInode.getType()).thenReturn(FSType.FILE);
        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(fileInode);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDir = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDir);

        removeFile.execute(path);

        // Verifica rimozione fisica dai repository
        verify(inodeRepo).remove(fileId);
        verify(dataStore).remove(fileId);

        // Verifica rimozione logica dalla directory padre
        verify(parentDir).removeEntry(fileName);
    }

    @Test
    void throwException_WhenFileIsDirectory() throws FSException {

        String path = "/home/cartella";
        String parentPath = "/home";
        String name = "cartella";
        int cwdId = 10;
        int dirId = 50;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(name);
        when(context.getCwd()).thenReturn(cwdId);


        Inode dirInode = mock(Inode.class);
        when(dirInode.getId()).thenReturn(dirId);
        when(dirInode.getType()).thenReturn(FSType.DIRECTORY);

        when(pathResolver.resolveOrThrow(path, cwdId)).thenReturn(dirInode);


        assertThrows(NotAFileException.class, () -> removeFile.execute(path));

        // Verifica sicurezza: nessuna rimozione effettuata
        verify(inodeRepo, never()).remove(anyInt());
        verify(dataStore, never()).remove(anyInt());
    }
}
