package business.FileSystem.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("SoftLink Model Tests")
class SoftLinkTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("creates softlink with name and target")
        void createsWithNameAndTarget() {
            SoftLink link = new SoftLink("shortcut", "/path/to/target");

            assertEquals("shortcut", link.getName());
            assertEquals("/path/to/target", link.getTargetPath());
        }

        @Test
        @DisplayName("handles relative target path")
        void handlesRelativeTarget() {
            SoftLink link = new SoftLink("link", "../other/file.txt");

            assertEquals("../other/file.txt", link.getTargetPath());
        }
    }

    @Nested
    @DisplayName("Getter Tests")
    class GetterTests {

        @Test
        @DisplayName("getName returns link name")
        void getNameReturnsName() {
            SoftLink link = new SoftLink("mylink", "/target");

            assertEquals("mylink", link.getName());
        }

        @Test
        @DisplayName("getTargetPath returns target")
        void getTargetPathReturnsTarget() {
            SoftLink link = new SoftLink("link", "/home/user/file.txt");

            assertEquals("/home/user/file.txt", link.getTargetPath());
        }
    }

    @Nested
    @DisplayName("Visitor Pattern Tests")
    class VisitorPatternTests {

        @Test
        @DisplayName("accept calls visitor with softlink")
        void acceptCallsVisitor() {
            SoftLink link = new SoftLink("alias", "/target");
            @SuppressWarnings("unchecked")
            FsVisitor<String> visitor = mock(FsVisitor.class);
            when(visitor.visit(link)).thenReturn("link-visited");

            String result = link.accept(visitor);

            assertEquals("link-visited", result);
            verify(visitor).visit(link);
        }
    }
}
