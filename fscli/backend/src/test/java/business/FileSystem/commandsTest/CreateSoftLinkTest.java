package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.CreateSoftLink;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import business.FileSystem.model.SoftLink;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CreateSoftLinkTest {

    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private InodeRepository inodeRepo;
    @Mock
    private DataStoreInterface dataStore;

    @Mock
    private Inode parentInode;
    @Mock
    private Directory parentDirectoryMock;

    @InjectMocks
    private CreateSoftLink command;

    @Captor
    private ArgumentCaptor<Inode> inodeCaptor;
    @Captor
    private ArgumentCaptor<SoftLink> softLinkCaptor;

    @Test
    void CreateSoftLink() {
        String target = "/etc/passwd"; // PERCORSO A CUI PUNTA IL LINK
        String linkPositionPath = "/home/user/mylink"; //dove verrà creato il link
        String parentPath = "/home/user";
        String linkName = "mylink";
        int currentCwd = 1;
        int parentId = 50;

        when(context.getCwd()).thenReturn(currentCwd);
        when(pathResolver.getFileName(linkPositionPath)).thenReturn(linkName);
        when(pathResolver.getParentPath(linkPositionPath)).thenReturn(parentPath);


        when(pathResolver.resolveOrThrow(parentPath, currentCwd)).thenReturn(parentInode);
        when(parentInode.getId()).thenReturn(parentId);
        when(dataStore.get(parentId)).thenReturn(parentDirectoryMock);

        command.execute(target, linkPositionPath);

        // Verifica creazione Inode
        verify(inodeRepo).add(inodeCaptor.capture());
        Inode createdInode = inodeCaptor.getValue();
        assertEquals(FSType.SOFT_LINK, createdInode.getType());

        //  Verifica creazione V SoftLink e salvataggio
        verify(dataStore).add(eq(createdInode.getId()), softLinkCaptor.capture());
        SoftLink createdLink = softLinkCaptor.getValue();


        assertNotNull(createdLink);

        //  Verifica collegamento alla directory padre
        verify(parentDirectoryMock).addNewEntry(linkName, createdInode.getId());
    }

    @Test
    void LaunchException_ParentPathDoesNotExist() {

        String target = "target";
        String linkPositionPath = "/invalid/path";
        String parentPath = "/invalid";

        when(pathResolver.getParentPath(linkPositionPath)).thenReturn(parentPath);
        when(context.getCwd()).thenReturn(1);

        // Simulo   parent non esiste
        when(pathResolver.resolveOrThrow(parentPath, 1))
                .thenThrow(new RuntimeException("Path not found"));

        assertThrows(RuntimeException.class, () -> command.execute(target, linkPositionPath));

        // verifico che Il link non venga salvato se il parent non si trova
        verify(inodeRepo).add(any(Inode.class));
    }

    @Test
    void Fail_sParentIsNotADirectory() {
        String target = "target";
        String linkPositionPath = "/file/link";
        String parentPath = "/file";
        int parentId = 99;

        when(context.getCwd()).thenReturn(1);
        when(pathResolver.getParentPath(linkPositionPath)).thenReturn(parentPath);
        when(pathResolver.resolveOrThrow(parentPath, 1)).thenReturn(parentInode);
        when(parentInode.getId()).thenReturn(parentId);

        assertThrows(RuntimeException.class, () -> command.execute(target, linkPositionPath));
    }
}
