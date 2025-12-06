package business.FileSystem;

import business.FileSystem.model.Directory;
import business.FileSystem.model.DirectoryEntry;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PathResolverTest {
    @Mock
    private InodeRepositoryInterface inodeTable;
    @Mock
    private DataStoreInterface dataStore;

    @InjectMocks
    private PathResolver pathResolver;


    private final int ROOT_ID = 0;
    private final int CWD_ID = 10;


    @Mock
    private Inode rootInode;
    @Mock
    private Directory rootDirectory;
    @Mock
    private Inode cwdInode;
    @Mock
    private Directory cwdDirectory;

    @BeforeEach
    void setUp() {
        pathResolver.setRootInodeId(ROOT_ID);

    }

    private void setupDirectoryMock(int id, Inode inodeMock, Directory dirMock) {
        when(inodeTable.get(id)).thenReturn(inodeMock);
        //laninent serve per evitare un atteggiamento troppo strict, se faccio when devo usarlo per forza, cosi no.
        lenient().when(inodeMock.getType()).thenReturn(FSType.DIRECTORY);
        lenient().when(dataStore.get(id)).thenReturn(dirMock);
    }

    private void setupDirEntry(Directory dirMock, String name, int targetId) {
        DirectoryEntry entry = mock(DirectoryEntry.class);
        when(entry.inodeId()).thenReturn(targetId);
        when(dirMock.getEntryByName(name)).thenReturn(entry);
    }

    @Test
    void getParentPath_WhenPathIsSimpleName() {
        assertEquals(".", pathResolver.getParentPath("file.txt"));
        assertEquals(".", pathResolver.getParentPath("directory"));
    }

    @Test
    void getParentPath_ReturnRoot_WhenPathIsInRoot() {
        assertEquals("/", pathResolver.getParentPath("/home"));
        assertEquals("/", pathResolver.getParentPath("/file.txt"));
    }

    @Test
    void getParentPath_ReturnParentPath_WhenPathIsNested() {
        assertEquals("/home", pathResolver.getParentPath("/home/user"));
        assertEquals("/var/log", pathResolver.getParentPath("/var/log/syslog"));
    }

    @Test
    void getParentPath_HandleNullOrEmpty() {
        assertEquals(".", pathResolver.getParentPath(null));
        assertEquals(".", pathResolver.getParentPath(""));
    }

    @Test
    void getFileName_ReturnLastname() {
        assertEquals("file.txt", pathResolver.getFileName("/home/user/file.txt"));
        assertEquals("user", pathResolver.getFileName("/home/user"));
        assertEquals("file.txt", pathResolver.getFileName("file.txt"));
    }

    @Test
    void returnRoot_whenPathIsSlash() {
        when(inodeTable.get(ROOT_ID)).thenReturn(rootInode);
        Inode result = pathResolver.resolvePath("/", CWD_ID);
        assertEquals(rootInode, result);
    }


    @Test
    void resolveAbsolutePath() {
        // Path: /home/user
        int homeId = 100;
        int userId = 101;
        Inode userInode = mock(Inode.class);

        setupDirectoryMock(ROOT_ID, rootInode, rootDirectory);
        setupDirEntry(rootDirectory, "home", homeId);

        Inode homeInode = mock(Inode.class);
        Directory homeDirectory = mock(Directory.class);
        setupDirectoryMock(homeId, homeInode, homeDirectory);
        setupDirEntry(homeDirectory, "user", userId);

        when(inodeTable.get(userId)).thenReturn(userInode);

        Inode result = pathResolver.resolvePath("/home/user", CWD_ID);


        assertEquals(userInode, result);
    }

    @Test
    void resolveRelativePath() {
        // Path: documents/readme.txt (relativo)
        int docId = 50;
        int fileId = 51;
        Inode fileInode = mock(Inode.class);


        setupDirectoryMock(CWD_ID, cwdInode, cwdDirectory);
        setupDirEntry(cwdDirectory, "documents", docId);


        Inode docInode = mock(Inode.class);
        Directory docDirectory = mock(Directory.class);
        setupDirectoryMock(docId, docInode, docDirectory);
        setupDirEntry(docDirectory, "readme.txt", fileId);


        when(inodeTable.get(fileId)).thenReturn(fileInode);


        Inode result = pathResolver.resolvePath("documents/readme.txt", CWD_ID);


        assertEquals(fileInode, result);
    }

    @Test
    void resolvePath_ShouldHandleParentNavigation() {
        // Path: ../sibling (esci da CWD e vai in sibling)
        // Struttura /root/parent/CWD  -> vogliamo andare a -> /root/parent/sibling

        int parentId = 99;
        int siblingId = 88;
        Inode siblingInode = mock(Inode.class);

        //  CWD (deve avere la entry "..")
        setupDirectoryMock(CWD_ID, cwdInode, cwdDirectory);
        setupDirEntry(cwdDirectory, "..", parentId);

        //  Parent Directory (deve avere la entry "sibling")
        Inode parentInode = mock(Inode.class);
        Directory parentDirectory = mock(Directory.class);
        setupDirectoryMock(parentId, parentInode, parentDirectory);
        setupDirEntry(parentDirectory, "sibling", siblingId);


        when(inodeTable.get(siblingId)).thenReturn(siblingInode);

        Inode result = pathResolver.resolvePath("../sibling", CWD_ID);

        assertEquals(siblingInode, result);
    }

    @Test
    void returnNullWhenPathIsMissing() {
        // Path: /home/missing
        int homeId = 100;


        setupDirectoryMock(ROOT_ID, rootInode, rootDirectory);
        setupDirEntry(rootDirectory, "home", homeId);

        // setup Di home
        Inode homeInode = mock(Inode.class);
        Directory homeDirectory = mock(Directory.class);
        setupDirectoryMock(homeId, homeInode, homeDirectory);

        //entry mancante
        when(homeDirectory.getEntryByName("missing")).thenReturn(null);

        Inode result = pathResolver.resolvePath("/home/missing", CWD_ID);


        assertNull(result);
    }

    @Test
    void HandleDotCurrentDirectory() {
        // Path: ./file
        int fileId = 200;
        Inode fileInode = mock(Inode.class);

        setupDirectoryMock(CWD_ID, cwdInode, cwdDirectory);
        setupDirEntry(cwdDirectory, "file", fileId);
        when(inodeTable.get(fileId)).thenReturn(fileInode);

        Inode result = pathResolver.resolvePath("./file", CWD_ID);
        assertEquals(fileInode, result);
    }
}

