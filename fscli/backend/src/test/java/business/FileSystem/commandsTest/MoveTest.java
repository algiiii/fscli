package business.FileSystem.commandsTest;

import business.FileSystem.PathResolverService;
import business.FileSystem.commands.Move;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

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

    @Mock
    private Inode sourceInode;
    @Mock
    private Inode sourceParentInode;
    @Mock
    private Directory sourceParentDir;

    @Mock
    private Inode destInode;
    @Mock
    private Inode destParentInode;
    @Mock
    private Directory destParentDir;
    @Mock
    private Directory destDir;
    @InjectMocks
    private Move command;

    private final int CWD = 1;
    private final int SOURCE_ID = 100;
    private final int SOURCE_PARENT_ID = 90;
    private final int DEST_ID = 200;
    private final int DEST_PARENT_ID = 190;

    //metodo per evitare di riscrivere sempre tutto quando mocko le source
    private void setupSourceMocks(String srcPath, String srcParentPath, String srcName) {
        when(context.getCwd()).thenReturn(CWD);


        when(pathResolver.resolveOrThrow(srcPath, CWD)).thenReturn(sourceInode);
        when(sourceInode.getId()).thenReturn(SOURCE_ID);


        when(pathResolver.getParentPath(srcPath)).thenReturn(srcParentPath);
        when(pathResolver.resolveOrThrow(srcParentPath, CWD)).thenReturn(sourceParentInode);
        when(sourceParentInode.getId()).thenReturn(SOURCE_PARENT_ID);
        when(dataStore.get(SOURCE_PARENT_ID)).thenReturn(sourceParentDir);


        when(pathResolver.getFileName(srcPath)).thenReturn(srcName);
    }

    @Test
    void Overwrite_WhenDestIsFile() {
        // Scenario: mv file1.txt existing_file.txt
        String srcPath = "/a/file1";
        String destPath = "/b/file2";
        String destName = "file2";
        String destParentPath = "/b";

        setupSourceMocks(srcPath, "/a", "file1");

        //set up Destinazione
        when(pathResolver.resolvePath(destPath, CWD)).thenReturn(destInode);
        when(destInode.getType()).thenReturn(FSType.FILE);
        when(destInode.getId()).thenReturn(DEST_ID);

        // Setup Parent Destinazione
        when(pathResolver.getParentPath(destPath)).thenReturn(destParentPath);
        when(pathResolver.resolveOrThrow(destParentPath, CWD)).thenReturn(destParentInode);
        when(destParentInode.getId()).thenReturn(DEST_PARENT_ID);
        when(dataStore.get(DEST_PARENT_ID)).thenReturn(destParentDir);
        when(pathResolver.getFileName(destPath)).thenReturn(destName);

        command.execute(srcPath, destPath);


        verify(destParentDir).removeEntry(destName);
        verify(dataStore).remove(DEST_ID);
        verify(inodeRepo).remove(DEST_ID);

        verify(sourceParentDir).removeEntry("file1");

        verify(destParentDir).addNewEntry(destName, SOURCE_ID);
    }

    @Test
    void MoveIntoDirectory_WhenDestIsDirectory() {
        // Scenario: mv file1.txt /folder/
        String srcPath = "/a/file1";
        String destPath = "/folder";
        String srcName = "file1";

        setupSourceMocks(srcPath, "/a", srcName);

        // Setup Destinazione esistente (DIRECTORY)
        when(pathResolver.resolvePath(destPath, CWD)).thenReturn(destInode);
        when(destInode.getType()).thenReturn(FSType.DIRECTORY);
        when(destInode.getId()).thenReturn(DEST_ID);

        // Setup oggetto  Directory di destinazione
        when(dataStore.get(DEST_ID)).thenReturn(destDir);


        command.execute(srcPath, destPath);


        //  Rimuove dal parent sorgente
        verify(sourceParentDir).removeEntry(srcName);

        //  Aggiunge alla directory destinazione (mantenendo il nome sorgente)
        verify(destDir).addNewEntry(srcName, SOURCE_ID);

        // Verifica che NON vengano cancellati inode (no overwrite)
        verify(inodeRepo, never()).remove(anyInt());
    }

    @Test
    void RenameOrMove_WhenDestDoesNotExist() {

        String srcPath = "/a/file1";
        String destPath = "/b/newname";
        String destParentPath = "/b";
        String newName = "newname";

        setupSourceMocks(srcPath, "/a", "file1");

        //   Destinazione NON esistente
        when(pathResolver.resolvePath(destPath, CWD)).thenReturn(null);

        //   Parent Destinazione
        when(pathResolver.getParentPath(destPath)).thenReturn(destParentPath);
        when(pathResolver.resolveOrThrow(destParentPath, CWD)).thenReturn(destParentInode);
        when(destParentInode.getId()).thenReturn(DEST_PARENT_ID);
        when(dataStore.get(DEST_PARENT_ID)).thenReturn(destParentDir);
        when(pathResolver.getFileName(destPath)).thenReturn(newName);


        command.execute(srcPath, destPath);

        // Assert
        //   Rimuove dal parent sorgente
        verify(sourceParentDir).removeEntry("file1");

        // Aggiunge al parent destinazione col NUOVO nome
        verify(destParentDir).addNewEntry(newName, SOURCE_ID);

        // Nessuna rimozione dal repo
        verify(inodeRepo, never()).remove(anyInt());
    }

}
