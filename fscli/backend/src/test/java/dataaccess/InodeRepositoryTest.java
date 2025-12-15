package dataaccess;

import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import dataaccess.fileSystem.InodeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("InodeRepository Tests")
class InodeRepositoryTest {

    private InodeRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InodeRepository();
    }

    @Nested
    @DisplayName("Add and Get Tests")
    class AddAndGetTests {

        @Test
        @DisplayName("add stores inode and get retrieves it")
        void addAndGetInode() {
            Inode mockInode = mock(Inode.class);
            when(mockInode.getId()).thenReturn(1);

            repository.add(mockInode);
            Inode retrieved = repository.get(1);

            assertSame(mockInode, retrieved);
        }

        @Test
        @DisplayName("get returns null for nonexistent id")
        void getReturnsNullForNonexistent() {
            Inode result = repository.get(999);

            assertNull(result);
        }

        @Test
        @DisplayName("add overwrites existing inode with same id")
        void addOverwritesExisting() {
            Inode first = mock(Inode.class);
            Inode second = mock(Inode.class);
            when(first.getId()).thenReturn(1);
            when(second.getId()).thenReturn(1);

            repository.add(first);
            repository.add(second);

            assertSame(second, repository.get(1));
        }

        @Test
        @DisplayName("stores multiple inodes with different ids")
        void storesMultipleInodes() {
            Inode inode1 = mock(Inode.class);
            Inode inode2 = mock(Inode.class);
            Inode inode3 = mock(Inode.class);
            when(inode1.getId()).thenReturn(1);
            when(inode2.getId()).thenReturn(2);
            when(inode3.getId()).thenReturn(3);

            repository.add(inode1);
            repository.add(inode2);
            repository.add(inode3);

            assertSame(inode1, repository.get(1));
            assertSame(inode2, repository.get(2));
            assertSame(inode3, repository.get(3));
        }
    }

    @Nested
    @DisplayName("Remove Tests")
    class RemoveTests {

        @Test
        @DisplayName("remove removes existing inode")
        void removeRemovesExisting() {
            Inode mockInode = mock(Inode.class);
            when(mockInode.getId()).thenReturn(1);
            repository.add(mockInode);

            repository.remove(1);

            assertNull(repository.get(1));
        }

        @Test
        @DisplayName("remove on nonexistent id does nothing")
        void removeOnNonexistentDoesNothing() {
            assertDoesNotThrow(() -> repository.remove(999));
        }

        @Test
        @DisplayName("remove only affects specified id")
        void removeOnlyAffectsSpecified() {
            Inode inode1 = mock(Inode.class);
            Inode inode2 = mock(Inode.class);
            when(inode1.getId()).thenReturn(1);
            when(inode2.getId()).thenReturn(2);
            repository.add(inode1);
            repository.add(inode2);

            repository.remove(1);

            assertNull(repository.get(1));
            assertSame(inode2, repository.get(2));
        }
    }

    @Nested
    @DisplayName("GetAll Tests")
    class GetAllTests {

        @Test
        @DisplayName("returns empty map when empty")
        void returnsEmptyMapWhenEmpty() {
            Map<Integer, Inode> all = repository.getAll();

            assertNotNull(all);
            assertTrue(all.isEmpty());
        }

        @Test
        @DisplayName("returns all stored inodes")
        void returnsAllStoredInodes() {
            Inode inode1 = mock(Inode.class);
            Inode inode2 = mock(Inode.class);
            when(inode1.getId()).thenReturn(1);
            when(inode2.getId()).thenReturn(2);
            repository.add(inode1);
            repository.add(inode2);

            Map<Integer, Inode> all = repository.getAll();

            assertEquals(2, all.size());
            assertSame(inode1, all.get(1));
            assertSame(inode2, all.get(2));
        }

        @Test
        @DisplayName("returns unmodifiable map")
        void returnsUnmodifiableMap() {
            Inode inode = mock(Inode.class);
            when(inode.getId()).thenReturn(1);
            repository.add(inode);

            Map<Integer, Inode> all = repository.getAll();

            assertThrows(UnsupportedOperationException.class,
                    () -> all.put(2, mock(Inode.class)));
        }
    }

    @Nested
    @DisplayName("Clear Tests")
    class ClearTests {

        @Test
        @DisplayName("clear removes all inodes")
        void clearRemovesAllInodes() {
            Inode inode1 = mock(Inode.class);
            Inode inode2 = mock(Inode.class);
            when(inode1.getId()).thenReturn(1);
            when(inode2.getId()).thenReturn(2);
            repository.add(inode1);
            repository.add(inode2);

            repository.clear();

            assertTrue(repository.getAll().isEmpty());
            assertNull(repository.get(1));
            assertNull(repository.get(2));
        }

        @Test
        @DisplayName("clear on empty repository does nothing")
        void clearOnEmptyDoesNothing() {
            assertDoesNotThrow(() -> repository.clear());
            assertTrue(repository.getAll().isEmpty());
        }

        @Test
        @DisplayName("can add after clear")
        void canAddAfterClear() {
            Inode inode = mock(Inode.class);
            when(inode.getId()).thenReturn(1);
            repository.add(inode);
            repository.clear();

            Inode newInode = mock(Inode.class);
            when(newInode.getId()).thenReturn(1);
            repository.add(newInode);

            assertSame(newInode, repository.get(1));
        }
    }

    @Nested
    @DisplayName("Edge Cases Tests")
    class EdgeCasesTests {

        @Test
        @DisplayName("handles zero id")
        void handlesZeroId() {
            Inode rootInode = mock(Inode.class);
            when(rootInode.getId()).thenReturn(0);

            repository.add(rootInode);

            assertSame(rootInode, repository.get(0));
        }

        @Test
        @DisplayName("handles negative id")
        void handlesNegativeId() {
            Inode inode = mock(Inode.class);
            when(inode.getId()).thenReturn(-1);

            repository.add(inode);

            assertSame(inode, repository.get(-1));
        }

        @Test
        @DisplayName("handles large id values")
        void handlesLargeIdValues() {
            Inode inode = mock(Inode.class);
            when(inode.getId()).thenReturn(Integer.MAX_VALUE);

            repository.add(inode);

            assertSame(inode, repository.get(Integer.MAX_VALUE));
        }
    }
}
