package business.FileSystem.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("File Model Tests")
class FileTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("creates file with name and extension")
        void createsWithNameAndExtension() {
            File file = new File("document", "txt");

            assertEquals("document", file.getName());
            assertEquals("txt", file.getExtension());
        }

        @Test
        @DisplayName("handles empty extension")
        void handlesEmptyExtension() {
            File file = new File("noext", "");

            assertEquals("noext", file.getName());
            assertEquals("", file.getExtension());
        }

        @Test
        @DisplayName("handles null extension")
        void handlesNullExtension() {
            File file = new File("noext", null);

            assertEquals("noext", file.getName());
            assertNull(file.getExtension());
        }
    }

    @Nested
    @DisplayName("Getter Tests")
    class GetterTests {

        @Test
        @DisplayName("getName returns name")
        void getNameReturnsName() {
            File file = new File("test", "pdf");

            assertEquals("test", file.getName());
        }

        @Test
        @DisplayName("getExtension returns extension")
        void getExtensionReturnsExtension() {
            File file = new File("image", "png");

            assertEquals("png", file.getExtension());
        }
    }

    @Nested
    @DisplayName("Visitor Pattern Tests")
    class VisitorPatternTests {

        @Test
        @DisplayName("accept calls visitor with file")
        void acceptCallsVisitor() {
            File file = new File("doc", "txt");
            @SuppressWarnings("unchecked")
            FsVisitor<String> visitor = mock(FsVisitor.class);
            when(visitor.visit(file)).thenReturn("file-visited");

            String result = file.accept(visitor);

            assertEquals("file-visited", result);
            verify(visitor).visit(file);
        }
    }
}
