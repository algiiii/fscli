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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class MoveTest {
    @Mock
    private PathResolverService pathResolver;
    @Mock
    private FileSystemContextInterface context;
    @Mock
    private DataStoreInterface dataStore;
    @Mock
    private InodeRepositoryInterface inodeRepo;

    @InjectMocks
    private Move moveCommand;

    @Test
    void rename_WhenDestDoesNotExist() throws FSException {
        // Scenario: mv old.txt new.txt (nella stessa cartella)
        String sourcePath = "old.txt";
        String destPath = "new.txt";
        String sourceName = "old.txt";
        String destName = "new.txt";

        int cwdId = 1;
        int sourceId = 10;
        int parentId = 99;

        when(context.getCwd()).thenReturn(cwdId);

        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getId()).thenReturn(sourceId);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);
        when(pathResolver.getFileName(sourcePath)).thenReturn(sourceName);

        when(pathResolver.getParentPath(sourcePath)).thenReturn("/");
        Inode parentInode = mock(Inode.class);
        when(parentInode.getId()).thenReturn(parentId);
        when(pathResolver.resolveOrThrow("/", cwdId)).thenReturn(parentInode);

        Directory parentDir = mock(Directory.class);
        when(dataStore.get(parentId)).thenReturn(parentDir);

        when(pathResolver.getParentPath(destPath)).thenReturn("/");
        when(pathResolver.getFileName(destPath)).thenReturn(destName);

        when(parentDir.getEntryByName(destName)).thenReturn(null);

        moveCommand.execute(sourcePath, destPath);

        verify(parentDir).removeEntry(sourceName);
        verify(parentDir).addNewEntry(destName, sourceId);
    }


    @Test
    void MoveInsideDirectory_WhenDestIsDirectory() throws FSException {
        // Scenario: mv file.txt cartella/
        String sourcePath = "file.txt";
        String destPath = "cartella";
        String sourceName = "file.txt";
        String destName = "cartella";

        int cwdId = 1;
        int sourceId = 10;
        int rootId = 99;
        int folderId = 50;

        when(context.getCwd()).thenReturn(cwdId);


        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getId()).thenReturn(sourceId);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);
        when(pathResolver.getFileName(sourcePath)).thenReturn(sourceName);


        when(pathResolver.getParentPath(sourcePath)).thenReturn("/");
        Inode rootInode = mock(Inode.class);
        when(rootInode.getId()).thenReturn(rootId);
        when(pathResolver.resolveOrThrow("/", cwdId)).thenReturn(rootInode);

        Directory rootDir = mock(Directory.class);
        when(dataStore.get(rootId)).thenReturn(rootDir);
        when(pathResolver.getParentPath(destPath)).thenReturn("/");
        when(pathResolver.getFileName(destPath)).thenReturn(destName);

        DirectoryEntry destEntry = new DirectoryEntry(folderId, destName);
        when(rootDir.getEntryByName(destName)).thenReturn(destEntry);

        Inode folderInode = mock(Inode.class);
        when(folderInode.getType()).thenReturn(FSType.DIRECTORY); // <--- È UNA DIRECTORY
        when(folderInode.getId()).thenReturn(folderId);
        when(inodeRepo.get(folderId)).thenReturn(folderInode);

        Directory targetFolderDir = mock(Directory.class);
        when(dataStore.get(folderId)).thenReturn(targetFolderDir);

        // Act
        moveCommand.execute(sourcePath, destPath);

        verify(rootDir).removeEntry(sourceName);
        verify(targetFolderDir).addNewEntry(sourceName, sourceId);
    }

    @Test
    void Overwrite_WhenDestIsFile() throws FSException {
        // Scenario: mv new.txt existing.txt
        String sourcePath = "new.txt";
        String destPath = "existing.txt";
        String sourceName = "new.txt";
        String destName = "existing.txt";

        int cwdId = 1;
        int sourceId = 10;
        int existingFileId = 20;
        int rootId = 99;

        when(context.getCwd()).thenReturn(cwdId);

        Inode sourceInode = mock(Inode.class);
        when(sourceInode.getId()).thenReturn(sourceId);
        when(pathResolver.resolveOrThrow(sourcePath, cwdId)).thenReturn(sourceInode);
        when(pathResolver.getFileName(sourcePath)).thenReturn(sourceName);

        when(pathResolver.getParentPath(sourcePath)).thenReturn("/");
        Inode rootInode = mock(Inode.class);
        when(rootInode.getId()).thenReturn(rootId);
        when(pathResolver.resolveOrThrow("/", cwdId)).thenReturn(rootInode);

        Directory rootDir = mock(Directory.class);
        when(dataStore.get(rootId)).thenReturn(rootDir);

        when(pathResolver.getParentPath(destPath)).thenReturn("/");
        when(pathResolver.getFileName(destPath)).thenReturn(destName);

        DirectoryEntry destEntry = new DirectoryEntry(existingFileId, destName);
        when(rootDir.getEntryByName(destName)).thenReturn(destEntry);

        Inode destInode = mock(Inode.class);
        when(destInode.getType()).thenReturn(FSType.FILE);
        when(destInode.getId()).thenReturn(existingFileId);
        when(inodeRepo.get(existingFileId)).thenReturn(destInode);

        moveCommand.execute(sourcePath, destPath);

        verify(rootDir).removeEntry(destName);
        verify(dataStore).remove(existingFileId);
        verify(inodeRepo).remove(existingFileId);


        verify(rootDir).removeEntry(sourceName);
        verify(rootDir).addNewEntry(destName, sourceId);
    }


}
