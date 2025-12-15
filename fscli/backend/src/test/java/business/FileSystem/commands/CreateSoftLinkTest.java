package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSObject;
import business.FileSystem.model.Inode;
import business.FileSystem.model.SoftLink;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateSoftLinkTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @InjectMocks
    private CreateSoftLink createSoftLink;

    @Test
    void CreateSoftLink_WhenParentExists() throws FSException {
        String targetPath = "/etc/passwd";
        String linkPositionPath = "/home/myLink";
        String parentPath = "/home";
        String linkName = "myLink";

        int cwdId = 10;
        int parentInodeId = 50;

        when(pathResolver.getFileName(linkPositionPath)).thenReturn(linkName);
        when(pathResolver.getParentPath(linkPositionPath)).thenReturn(parentPath);
        when(context.getCwd()).thenReturn(cwdId);

        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentInodeId);

        when(pathResolver.resolveOrThrow(parentPath, cwdId)).thenReturn(parentInode);

        Directory parentDirMock = mock(Directory.class);
        when(dataStore.get(parentInodeId)).thenReturn(parentDirMock);

        createSoftLink.execute(targetPath, linkPositionPath);

        verify(inodeRepo).add(any(Inode.class));

        verify(dataStore).add(anyInt(), any(SoftLink.class));

        verify(parentDirMock).addNewEntry(eq(linkName), anyInt());
    }

    @Test
    void ThrowException_WhenParentPathNotFound() throws FSException {
        String targetPath = "/target";
        String linkPositionPath = "/invalid/path/link";
        String parentPath = "/invalid/path";
        int cwdId = 10;

        when(pathResolver.getParentPath(linkPositionPath)).thenReturn(parentPath);
        when(context.getCwd()).thenReturn(cwdId);

        when(pathResolver.resolveOrThrow(parentPath, cwdId))
                .thenThrow(new PathNotFoundException("Directory not found"));

        assertThrows(FSException.class, () -> createSoftLink.execute(targetPath, linkPositionPath));

        verify(dataStore, never()).add(anyInt(), any(FSObject.class));
        verify(inodeRepo, never()).add(any());
    }
}
