package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
import exceptions.PathNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.parallel.Execution;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @InjectMocks
    private RemoveDirectory removeDirectory;

    @Test
    void removeDirectory_WhenValid() throws FSException {

        String path = "/home/toremove";
        String parentPath = "/home";
        String dirName = "toremove";
        int cwdId = 10;
        int parentId = 5;
        int targetId = 20;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(dirName);
        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDir = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDir);

        DirectoryEntry targetEntry = new DirectoryEntry(targetId, dirName);
        when(parentDir.getEntryByName(dirName)).thenReturn(targetEntry);

        Inode targetInode = mock(Inode.class);
        when(targetInode.getId()).thenReturn(targetId);
        when(targetInode.getType()).thenReturn(FSType.DIRECTORY);
        when(inodeRepo.get(targetId)).thenReturn(targetInode);

        removeDirectory.execute(path);


        // Verifica rimozione dal DataStore
        verify(dataStore).remove(targetId);
        // Verifica rimozione dal Repository Inode
        verify(inodeRepo).remove(targetId);
        // Verifica rimozione entry dalla directory padre
        verify(parentDir).removeEntry(dirName);
    }

    @Test
    void throwException_WhenDirectoryNotFound() throws FSException {
        // Arrange
        String path = "/home/missing";
        String parentPath = "/home";
        String dirName = "missing";
        int cwdId = 10;
        int parentId = 5;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(dirName);
        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDir = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDir);


        when(parentDir.getEntryByName(dirName)).thenReturn(null);
        assertThrows(FSException.class, () -> removeDirectory.execute(path));

        verify(dataStore, never()).remove(anyInt());
    }

    @Test
    void throwException_WhenTargetNotDirectory() throws FSException {
        // Arrange
        String path = "/home/file.txt";
        String parentPath = "/home";
        String name = "file.txt";
        int cwdId = 10;
        int parentId = 5;
        int targetId = 99;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(pathResolver.getFileName(path)).thenReturn(name);
        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDir = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDir);
        when(parentDir.getEntryByName(name)).thenReturn(new DirectoryEntry(targetId, name));


        Inode targetInode = mock(Inode.class);
        when(targetInode.getType()).thenReturn(FSType.FILE); // <--- Non è una directory
        when(inodeRepo.get(targetId)).thenReturn(targetInode);

        assertThrows(FSException.class, () -> removeDirectory.execute(path));

        verify(dataStore, never()).remove(anyInt());
    }

    @Test
    void execute_ShouldThrowException_WhenParentPathInvalid() throws FSException {
        String path = "/invalid/dir";
        String parentPath = "/invalid";
        int cwdId = 1;

        when(pathResolver.getParentPath(path)).thenReturn(parentPath);
        when(context.getCwd()).thenReturn(cwdId);

        when(pathResolver.resolveOrThrow(parentPath, cwdId))
                .thenThrow(new PathNotFoundException("Parent not found"));


        assertThrows(FSException.class, () -> removeDirectory.execute(path));
    }
}
