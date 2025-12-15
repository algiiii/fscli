package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import exceptions.FSException;
import exceptions.FileAlreadyExistsException;
import exceptions.NoSuchFileOrDirectory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateHardLinkTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private CreateHardLink createHardLink;

    @Test
    void CreateHardLink_WhenPathsAreValid() throws FSException {
        String sourcePath = "/home/fileOriginale.txt";
        String destPath = "/home/backup/linkAlFile.txt";
        String targetDirPath = "/home/backup";
        String targetFileName = "linkAlFile.txt";

        int cwdId = 10;
        int sourceInodeId = 100;
        int targetDirInodeId = 200;

        when(context.getCwd()).thenReturn(cwdId);

        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getType()).thenReturn(FSType.FILE);
        when(sourceInode.getId()).thenReturn(sourceInodeId);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);

        when(pathResolver.getParentPath(destPath)).thenReturn(targetDirPath);
        when(pathResolver.getFileName(destPath)).thenReturn(targetFileName);

        Inode targetDirInode = mock(Inode.class);
        when(targetDirInode.getType()).thenReturn(FSType.DIRECTORY);
        when(targetDirInode.getId()).thenReturn(targetDirInodeId);
        when(pathResolver.resolveOrThrow(targetDirPath, cwdId)).thenReturn(targetDirInode);

        Directory targetDirMock = mock(Directory.class);
        when(dataStore.get(targetDirInodeId)).thenReturn(targetDirMock);

        when(targetDirMock.getEntryByName(targetFileName)).thenReturn(null);

        createHardLink.execute(sourcePath, destPath);
        verify(targetDirMock).addNewEntry(targetFileName, sourceInodeId);

        verify(sourceInode).increaseLinkCount();
    }

    @Test
    void throwException_WhentargetParentNotFound() throws FSException {
        // Arrange
        String sourcePath = "file.txt";
        String destPath = "/cartellaInesistente/link";
        String targetDirPath = "/cartellaInesistente";
        int cwdId = 1;

        when(context.getCwd()).thenReturn(cwdId);

        // Sorgente OK
        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getType()).thenReturn(FSType.FILE);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);

        // Destinazione KO
        when(pathResolver.getParentPath(destPath)).thenReturn(targetDirPath);

        // Il parent della destinazione non si trova
        when(pathResolver.resolveOrThrow(targetDirPath, cwdId))
                .thenThrow(new NoSuchFileOrDirectory("Parent non trovato"));

        // Act & Assert
        assertThrows(NoSuchFileOrDirectory.class, () -> createHardLink.execute(sourcePath, destPath));
    }

    @Test
    void throwException_whenAlredyExist() throws FSException {
        // Arrange
        String sourcePath = "file.txt";
        String destPath = "linkEsistente";
        String targetDirName = ".";
        String fileName = "linkEsistente";
        int cwdId = 1;
        int targetDirId = 99;

        when(context.getCwd()).thenReturn(cwdId);

        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getType()).thenReturn(FSType.FILE);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);

        when(pathResolver.getParentPath(destPath)).thenReturn(targetDirName);
        when(pathResolver.getFileName(destPath)).thenReturn(fileName);

        Inode targetDirInode = mock(Inode.class);
        when(targetDirInode.getType()).thenReturn(FSType.DIRECTORY);
        when(targetDirInode.getId()).thenReturn(targetDirId);
        when(pathResolver.resolveOrThrow(targetDirName, cwdId)).thenReturn(targetDirInode);

        Directory targetDir = mock(Directory.class);
        when(dataStore.get(targetDirId)).thenReturn(targetDir);

        when(targetDir.getEntryByName(fileName)).thenReturn(mock(DirectoryEntry.class));

        assertThrows(FileAlreadyExistsException.class, () -> createHardLink.execute(sourcePath, destPath));

        verify(sourceInode, never()).increaseLinkCount();
    }
}
