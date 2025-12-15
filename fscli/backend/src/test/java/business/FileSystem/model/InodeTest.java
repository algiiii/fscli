package business.FileSystem.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Inode Model Tests")
class InodeTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("creates inode with id, type and linkcount")
        void createsWithAllParams() {
            Inode inode = new Inode(1, FSType.FILE, 2);

            assertEquals(1, inode.getId());
            assertEquals(FSType.FILE, inode.getType());
            assertEquals(2, inode.getLinkCount());
        }

        @Test
        @DisplayName("creates directory inode")
        void createsDirectoryInode() {
            Inode inode = new Inode(0, FSType.DIRECTORY, 3);

            assertEquals(FSType.DIRECTORY, inode.getType());
        }

        @Test
        @DisplayName("creates softlink inode")
        void createsSoftLinkInode() {
            Inode inode = new Inode(5, FSType.SOFT_LINK, 1);

            assertEquals(FSType.SOFT_LINK, inode.getType());
        }
    }

    @Nested
    @DisplayName("LinkCount Tests")
    class LinkCountTests {

        @Test
        @DisplayName("increaseLinkCount increases count")
        void increaseIncreasesCount() {
            Inode inode = new Inode(1, FSType.FILE, 1);

            inode.increaseLinkCount();

            assertEquals(2, inode.getLinkCount());
        }

        @Test
        @DisplayName("decreaseLinkCount decreases count")
        void decreaseDecreasesCount() {
            Inode inode = new Inode(1, FSType.FILE, 3);

            inode.decreaseLinkCount();

            assertEquals(2, inode.getLinkCount());
        }

        @Test
        @DisplayName("multiple increases")
        void multipleIncreases() {
            Inode inode = new Inode(1, FSType.FILE, 1);

            inode.increaseLinkCount();
            inode.increaseLinkCount();
            inode.increaseLinkCount();

            assertEquals(4, inode.getLinkCount());
        }

        @Test
        @DisplayName("decreaseLinkCount does not go below zero")
        void decreaseDoesNotGoBelowZero() {
            Inode inode = new Inode(1, FSType.FILE, 0);

            inode.decreaseLinkCount();

            assertEquals(0, inode.getLinkCount());
        }

        @Test
        @DisplayName("linkcount reaches zero")
        void linkcountReachesZero() {
            Inode inode = new Inode(1, FSType.FILE, 1);
            inode.decreaseLinkCount();

            assertEquals(0, inode.getLinkCount());
        }
    }

    @Nested
    @DisplayName("Getter Tests")
    class GetterTests {

        @Test
        @DisplayName("getId returns id")
        void getIdReturnsId() {
            Inode inode = new Inode(42, FSType.FILE, 1);

            assertEquals(42, inode.getId());
        }

        @Test
        @DisplayName("getType returns type")
        void getTypeReturnsType() {
            Inode inode = new Inode(1, FSType.DIRECTORY, 1);

            assertEquals(FSType.DIRECTORY, inode.getType());
        }
    }
}
