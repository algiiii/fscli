package business.FileSystem.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("FileSystemContext Tests")
class FileSystemContextTest {

    private FileSystemContext context;

    @BeforeEach
    void setUp() {
        context = new FileSystemContext();
    }

    @Nested
    @DisplayName("CWD Tests")
    class CwdTests {

        @Test
        @DisplayName("initial cwd is 0")
        void initialCwdIsZero() {
            assertEquals(0, context.getCwd());
        }

        @Test
        @DisplayName("setCwd updates cwd")
        void setCwdUpdatesCwd() {
            context.setCwd(5);

            assertEquals(5, context.getCwd());
        }

        @Test
        @DisplayName("can change cwd multiple times")
        void canChangeCwdMultipleTimes() {
            context.setCwd(1);
            assertEquals(1, context.getCwd());

            context.setCwd(10);
            assertEquals(10, context.getCwd());

            context.setCwd(100);
            assertEquals(100, context.getCwd());
        }
    }

    @Nested
    @DisplayName("RootInode Tests")
    class RootInodeTests {

        @Test
        @DisplayName("initial rootInode is 0")
        void initialRootInodeIsZero() {
            assertEquals(0, context.getRootInode());
        }

        @Test
        @DisplayName("setRootInode updates rootInode")
        void setRootInodeUpdatesRootInode() {
            context.setRootInode(1);

            assertEquals(1, context.getRootInode());
        }

        @Test
        @DisplayName("can change rootInode multiple times")
        void canChangeRootInodeMultipleTimes() {
            context.setRootInode(0);
            assertEquals(0, context.getRootInode());

            context.setRootInode(42);
            assertEquals(42, context.getRootInode());
        }
    }

    @Nested
    @DisplayName("Combined Operations Tests")
    class CombinedOperationsTests {

        @Test
        @DisplayName("cwd and rootInode are independent")
        void cwdAndRootInodeAreIndependent() {
            context.setCwd(5);
            context.setRootInode(1);

            assertEquals(5, context.getCwd());
            assertEquals(1, context.getRootInode());

            context.setCwd(10);
            assertEquals(10, context.getCwd());
            assertEquals(1, context.getRootInode()); // unchanged
        }
    }
}
