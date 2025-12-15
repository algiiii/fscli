package business.FileSystem.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Directory Model Tests")
class DirectoryTest {

    private Directory directory;

    @BeforeEach
    void setUp() {
        directory = new Directory("testdir");
    }

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("creates directory with name")
        void createsWithName() {
            Directory dir = new Directory("mydir");

            assertEquals("mydir", dir.getName());
        }

        @Test
        @DisplayName("starts with empty entries")
        void startsEmpty() {
            Directory dir = new Directory("empty");

            assertTrue(dir.getEntries().isEmpty());
        }
    }

    @Nested
    @DisplayName("AddNewEntry Tests")
    class AddNewEntryTests {

        @Test
        @DisplayName("adds entry to directory")
        void addsEntry() {
            directory.addNewEntry("file.txt", 1);

            assertEquals(1, directory.getEntries().size());
        }

        @Test
        @DisplayName("adds multiple entries")
        void addsMultipleEntries() {
            directory.addNewEntry("file1.txt", 1);
            directory.addNewEntry("file2.txt", 2);
            directory.addNewEntry("subdir", 3);

            assertEquals(3, directory.getEntries().size());
        }

        @Test
        @DisplayName("entry has correct name and id")
        void entryHasCorrectData() {
            directory.addNewEntry("test.txt", 42);

            DirectoryEntry entry = directory.getEntryByName("test.txt");
            assertNotNull(entry);
            assertEquals("test.txt", entry.name());
            assertEquals(42, entry.inodeId());
        }
    }

    @Nested
    @DisplayName("RemoveEntry Tests")
    class RemoveEntryTests {

        @Test
        @DisplayName("removes existing entry")
        void removesExisting() {
            directory.addNewEntry("file.txt", 1);
            directory.addNewEntry("keep.txt", 2);

            directory.removeEntry("file.txt");

            assertEquals(1, directory.getEntries().size());
            assertNull(directory.getEntryByName("file.txt"));
            assertNotNull(directory.getEntryByName("keep.txt"));
        }

        @Test
        @DisplayName("remove nonexistent entry does nothing")
        void removeNonexistentDoesNothing() {
            directory.addNewEntry("file.txt", 1);

            directory.removeEntry("missing.txt");

            assertEquals(1, directory.getEntries().size());
        }

        @Test
        @DisplayName("removes all matching entries")
        void removesAllMatching() {
            directory.addNewEntry("dup", 1);
            directory.addNewEntry("dup", 2); // duplicate name

            directory.removeEntry("dup");

            assertTrue(directory.getEntries().isEmpty());
        }
    }

    @Nested
    @DisplayName("GetEntryByName Tests")
    class GetEntryByNameTests {

        @Test
        @DisplayName("returns entry when found")
        void returnsEntryWhenFound() {
            directory.addNewEntry("target.txt", 5);

            DirectoryEntry entry = directory.getEntryByName("target.txt");

            assertNotNull(entry);
            assertEquals(5, entry.inodeId());
        }

        @Test
        @DisplayName("returns null when not found")
        void returnsNullWhenNotFound() {
            directory.addNewEntry("other.txt", 1);

            DirectoryEntry entry = directory.getEntryByName("missing.txt");

            assertNull(entry);
        }

        @Test
        @DisplayName("finds dot entry")
        void findsDotEntry() {
            directory.addNewEntry(".", 0);

            DirectoryEntry entry = directory.getEntryByName(".");

            assertNotNull(entry);
        }

        @Test
        @DisplayName("finds dotdot entry")
        void findsDotDotEntry() {
            directory.addNewEntry("..", 0);

            DirectoryEntry entry = directory.getEntryByName("..");

            assertNotNull(entry);
        }
    }

    @Nested
    @DisplayName("GetEntries Tests")
    class GetEntriesTests {

        @Test
        @DisplayName("returns unmodifiable list")
        void returnsUnmodifiableList() {
            directory.addNewEntry("file.txt", 1);

            List<DirectoryEntry> entries = directory.getEntries();

            assertThrows(UnsupportedOperationException.class,
                    () -> entries.add(new DirectoryEntry(2, "new.txt")));
        }

        @Test
        @DisplayName("returns all entries")
        void returnsAllEntries() {
            directory.addNewEntry("a", 1);
            directory.addNewEntry("b", 2);
            directory.addNewEntry("c", 3);

            List<DirectoryEntry> entries = directory.getEntries();

            assertEquals(3, entries.size());
        }
    }

    @Nested
    @DisplayName("Visitor Pattern Tests")
    class VisitorPatternTests {

        @Test
        @DisplayName("accept calls visitor with directory")
        void acceptCallsVisitor() {
            @SuppressWarnings("unchecked")
            FsVisitor<String> visitor = mock(FsVisitor.class);
            when(visitor.visit(directory)).thenReturn("visited");

            String result = directory.accept(visitor);

            assertEquals("visited", result);
            verify(visitor).visit(directory);
        }
    }
}
