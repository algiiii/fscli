package dataaccess;

import business.FileSystem.model.Directory;
import business.FileSystem.model.FSObject;
import business.FileSystem.model.File;
import dataaccess.fileSystem.DataStore;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("DataStore Tests")
class DataStoreTest {

    private DataStore dataStore;

    @BeforeEach
    void setUp() {
        dataStore = new DataStore();
    }

    @Nested
    @DisplayName("Add and Get Tests")
    class AddAndGetTests {

        @Test
        @DisplayName("add stores object and get retrieves it")
        void addAndGetObject() {
            FSObject mockObject = mock(File.class);
            int inodeId = 1;

            dataStore.add(inodeId, mockObject);
            FSObject retrieved = dataStore.get(inodeId);

            assertSame(mockObject, retrieved);
        }

        @Test
        @DisplayName("get returns null for nonexistent inode")
        void getReturnsNullForNonexistent() {
            FSObject result = dataStore.get(999);

            assertNull(result);
        }

        @Test
        @DisplayName("add overwrites existing object with same inode")
        void addOverwritesExisting() {
            FSObject first = mock(File.class);
            FSObject second = mock(Directory.class);
            int inodeId = 1;

            dataStore.add(inodeId, first);
            dataStore.add(inodeId, second);

            assertSame(second, dataStore.get(inodeId));
        }

        @Test
        @DisplayName("stores multiple objects with different inodes")
        void storesMultipleObjects() {
            FSObject obj1 = mock(File.class);
            FSObject obj2 = mock(Directory.class);
            FSObject obj3 = mock(File.class);

            dataStore.add(1, obj1);
            dataStore.add(2, obj2);
            dataStore.add(3, obj3);

            assertSame(obj1, dataStore.get(1));
            assertSame(obj2, dataStore.get(2));
            assertSame(obj3, dataStore.get(3));
        }
    }

    @Nested
    @DisplayName("Remove Tests")
    class RemoveTests {

        @Test
        @DisplayName("remove removes existing object")
        void removeRemovesExisting() {
            FSObject mockObject = mock(File.class);
            dataStore.add(1, mockObject);

            dataStore.remove(1);

            assertNull(dataStore.get(1));
        }

        @Test
        @DisplayName("remove on nonexistent inode does nothing")
        void removeOnNonexistentDoesNothing() {
            assertDoesNotThrow(() -> dataStore.remove(999));
        }

        @Test
        @DisplayName("remove only affects specified inode")
        void removeOnlyAffectsSpecified() {
            FSObject obj1 = mock(File.class);
            FSObject obj2 = mock(Directory.class);
            dataStore.add(1, obj1);
            dataStore.add(2, obj2);

            dataStore.remove(1);

            assertNull(dataStore.get(1));
            assertSame(obj2, dataStore.get(2));
        }
    }

    @Nested
    @DisplayName("GetNameByInodeId Tests")
    class GetNameByInodeIdTests {

        @Test
        @DisplayName("returns name of stored object")
        void returnsNameOfStoredObject() {
            FSObject mockObject = mock(File.class);
            when(mockObject.getName()).thenReturn("test.txt");
            dataStore.add(1, mockObject);

            String name = dataStore.getNameByInodeId(1);

            assertEquals("test.txt", name);
        }

        @Test
        @DisplayName("returns name for directory")
        void returnsNameForDirectory() {
            FSObject mockDir = mock(Directory.class);
            when(mockDir.getName()).thenReturn("documents");
            dataStore.add(1, mockDir);

            String name = dataStore.getNameByInodeId(1);

            assertEquals("documents", name);
        }
    }

    @Nested
    @DisplayName("GetAll Tests")
    class GetAllTests {

        @Test
        @DisplayName("returns empty map when empty")
        void returnsEmptyMapWhenEmpty() {
            Map<Integer, FSObject> all = dataStore.getAll();

            assertNotNull(all);
            assertTrue(all.isEmpty());
        }

        @Test
        @DisplayName("returns all stored objects")
        void returnsAllStoredObjects() {
            FSObject obj1 = mock(File.class);
            FSObject obj2 = mock(Directory.class);
            dataStore.add(1, obj1);
            dataStore.add(2, obj2);

            Map<Integer, FSObject> all = dataStore.getAll();

            assertEquals(2, all.size());
            assertSame(obj1, all.get(1));
            assertSame(obj2, all.get(2));
        }

        @Test
        @DisplayName("returns unmodifiable map")
        void returnsUnmodifiableMap() {
            dataStore.add(1, mock(File.class));

            Map<Integer, FSObject> all = dataStore.getAll();

            assertThrows(UnsupportedOperationException.class,
                    () -> all.put(2, mock(File.class)));
        }
    }

    @Nested
    @DisplayName("Clear Tests")
    class ClearTests {

        @Test
        @DisplayName("clear removes all objects")
        void clearRemovesAllObjects() {
            dataStore.add(1, mock(File.class));
            dataStore.add(2, mock(Directory.class));
            dataStore.add(3, mock(File.class));

            dataStore.clear();

            assertTrue(dataStore.getAll().isEmpty());
            assertNull(dataStore.get(1));
            assertNull(dataStore.get(2));
            assertNull(dataStore.get(3));
        }

        @Test
        @DisplayName("clear on empty store does nothing")
        void clearOnEmptyDoesNothing() {
            assertDoesNotThrow(() -> dataStore.clear());
            assertTrue(dataStore.getAll().isEmpty());
        }

        @Test
        @DisplayName("can add after clear")
        void canAddAfterClear() {
            dataStore.add(1, mock(File.class));
            dataStore.clear();

            FSObject newObj = mock(Directory.class);
            dataStore.add(1, newObj);

            assertSame(newObj, dataStore.get(1));
        }
    }
}
