package business.FileSystem;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PathResolverTest {
    @Mock
    private InodeRepositoryInterface inodeRepo;
    @Mock
    private DataStoreInterface dataStore;
    private PathResolver pathResolver;

    @BeforeEach
    void setUp() {
        pathResolver = new PathResolver(inodeRepo, dataStore);
        pathResolver.setRootInodeId(0);

    }


    @Test
    void testResolvePath_ShouldReturnCorrectInode() {

        Inode rootInodeMock = mock(Inode.class);
        //setto io cosa deve returnare quando faccio get Id e le varie funzioni
        when(rootInodeMock.getId()).thenReturn(0);
        when(rootInodeMock.getType()).thenReturn(FSType.DIRECTORY);
        when(rootInodeMock.getType()).thenReturn(FSType.DIRECTORY);

        Inode homeInodeMock = mock(Inode.class);
        when(homeInodeMock.getId()).thenReturn(100);


        Directory rootDirectory = new Directory("/");
        rootDirectory.addNewEntry("home", 100);

        when(inodeRepo.get(0)).thenReturn(rootInodeMock);

        when(dataStore.get(0)).thenReturn(rootDirectory);

        when(inodeRepo.get(100)).thenReturn(homeInodeMock);

        Inode result = pathResolver.resolvePath("/home", 0);

        assertNotNull(result);
        assertEquals(100, result.getId());

    }
}

