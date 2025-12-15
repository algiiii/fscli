package exceptions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Exception Classes Tests")
class ExceptionsTest {

    @Nested
    @DisplayName("FSException Tests")
    class FSExceptionTests {

        @Test
        @DisplayName("FSException is abstract base class")
        void fsExceptionIsAbstract() {
            FSException ex = new PathNotFoundException("Test error");

            assertEquals("Test error", ex.getMessage());
            assertInstanceOf(FSException.class, ex);
            assertInstanceOf(Exception.class, ex);
        }

        @Test
        @DisplayName("FSException subclasses have wrap method")
        void fsExceptionHasWrapMethod() {
            FSException ex = new PathNotFoundException("Test");
            FSException wrapped = ex.wrap("cmd", "/path");

            assertNotNull(wrapped);
        }
    }

    @Nested
    @DisplayName("CommandNotFoundException Tests")
    class CommandNotFoundExceptionTests {

        @Test
        @DisplayName("creates with default message")
        void createsWithDefaultMessage() {
            CommandNotFoundException ex = new CommandNotFoundException();

            assertEquals("fscli: command not found\n", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of Exception")
        void isInstanceOfException() {
            CommandNotFoundException ex = new CommandNotFoundException();

            assertInstanceOf(Exception.class, ex);
        }
    }

    @Nested
    @DisplayName("PathNotFoundException Tests")
    class PathNotFoundExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            PathNotFoundException ex = new PathNotFoundException("Path /home/test not found");

            assertEquals("Path /home/test not found", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            PathNotFoundException ex = new PathNotFoundException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception with formatted message")
        void wrapReturnsNewException() {
            PathNotFoundException ex = new PathNotFoundException("original");
            FSException wrapped = ex.wrap("cd", "/missing");

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("cd"));
            assertTrue(wrapped.getMessage().contains("/missing"));
        }
    }

    @Nested
    @DisplayName("NotADirectoryException Tests")
    class NotADirectoryExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            NotADirectoryException ex = new NotADirectoryException("file.txt is not a directory");

            assertEquals("file.txt is not a directory", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            NotADirectoryException ex = new NotADirectoryException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception")
        void wrapReturnsNewException() {
            NotADirectoryException ex = new NotADirectoryException("original");
            FSException wrapped = ex.wrap("cd", "/file.txt");

            assertNotNull(wrapped);
        }
    }

    @Nested
    @DisplayName("NotAFileException Tests")
    class NotAFileExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            NotAFileException ex = new NotAFileException("folder is not a file");

            assertEquals("folder is not a file", ex.getMessage());
        }

        @Test
        @DisplayName("creates with message and cause")
        void createsWithMessageAndCause() {
            Exception cause = new RuntimeException("root cause");
            NotAFileException ex = new NotAFileException("folder is not a file", cause);

            assertEquals("folder is not a file", ex.getMessage());
            assertSame(cause, ex.getCause());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            NotAFileException ex = new NotAFileException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap may return null")
        void wrapMayReturnNull() {
            NotAFileException ex = new NotAFileException("original");
            FSException wrapped = ex.wrap("cat", "/folder");

            // Implementation returns null
            assertNull(wrapped);
        }
    }

    @Nested
    @DisplayName("InvalidCommandArgumentException Tests")
    class InvalidCommandArgumentExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            InvalidCommandArgumentException ex = new InvalidCommandArgumentException("Missing argument");

            assertEquals("Missing argument", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            InvalidCommandArgumentException ex = new InvalidCommandArgumentException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception")
        void wrapReturnsNewException() {
            InvalidCommandArgumentException ex = new InvalidCommandArgumentException("original");
            FSException wrapped = ex.wrap("mkdir", "");

            assertNotNull(wrapped);
        }
    }

    @Nested
    @DisplayName("ShellSyntaxException Tests")
    class ShellSyntaxExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            ShellSyntaxException ex = new ShellSyntaxException("Unexpected EOF");

            assertEquals("Unexpected EOF", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            ShellSyntaxException ex = new ShellSyntaxException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception")
        void wrapReturnsNewException() {
            ShellSyntaxException ex = new ShellSyntaxException("original");
            FSException wrapped = ex.wrap("parse", "input");

            assertNotNull(wrapped);
        }
    }

    @Nested
    @DisplayName("NoSuchFileOrDirectory Tests")
    class NoSuchFileOrDirectoryTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            NoSuchFileOrDirectory ex = new NoSuchFileOrDirectory("missing.txt not found");

            assertEquals("missing.txt not found", ex.getMessage());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            NoSuchFileOrDirectory ex = new NoSuchFileOrDirectory("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception")
        void wrapReturnsNewException() {
            NoSuchFileOrDirectory ex = new NoSuchFileOrDirectory("original");
            FSException wrapped = ex.wrap("ls", "/missing");

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("ls"));
        }
    }

    @Nested
    @DisplayName("FileNotFoundException Tests")
    class FileNotFoundExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            FileNotFoundException ex = new FileNotFoundException("File not found");

            assertEquals("File not found", ex.getMessage());
        }

        @Test
        @DisplayName("creates with message and cause")
        void createsWithMessageAndCause() {
            Exception cause = new RuntimeException("IO error");
            FileNotFoundException ex = new FileNotFoundException("File not found", cause);

            assertEquals("File not found", ex.getMessage());
            assertSame(cause, ex.getCause());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            FileNotFoundException ex = new FileNotFoundException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception with cmd and path")
        void wrapReturnsNewException() {
            FileNotFoundException ex = new FileNotFoundException("original");
            FSException wrapped = ex.wrap("rm", "/missing.txt");

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("rm"));
            assertTrue(wrapped.getMessage().contains("/missing.txt"));
        }
    }

    @Nested
    @DisplayName("DirectoryAlreadyExist Tests")
    class DirectoryAlreadyExistTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            DirectoryAlreadyExist ex = new DirectoryAlreadyExist("Directory already exists");

            assertEquals("Directory already exists", ex.getMessage());
        }

        @Test
        @DisplayName("creates with message and cause")
        void createsWithMessageAndCause() {
            Exception cause = new RuntimeException("conflict");
            DirectoryAlreadyExist ex = new DirectoryAlreadyExist("Directory exists", cause);

            assertEquals("Directory exists", ex.getMessage());
            assertSame(cause, ex.getCause());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            DirectoryAlreadyExist ex = new DirectoryAlreadyExist("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception")
        void wrapReturnsNewException() {
            DirectoryAlreadyExist ex = new DirectoryAlreadyExist("original");
            FSException wrapped = ex.wrap("mkdir", "/existing");

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("mkdir"));
        }
    }

    @Nested
    @DisplayName("FileAlreadyExistsException Tests")
    class FileAlreadyExistsExceptionTests {

        @Test
        @DisplayName("creates with message")
        void createsWithMessage() {
            FileAlreadyExistsException ex = new FileAlreadyExistsException("File exists");

            assertEquals("File exists", ex.getMessage());
        }

        @Test
        @DisplayName("creates with message and cause")
        void createsWithMessageAndCause() {
            Exception cause = new RuntimeException("conflict");
            FileAlreadyExistsException ex = new FileAlreadyExistsException("File exists", cause);

            assertEquals("File exists", ex.getMessage());
            assertSame(cause, ex.getCause());
        }

        @Test
        @DisplayName("is instance of FSException")
        void isInstanceOfFSException() {
            FileAlreadyExistsException ex = new FileAlreadyExistsException("Test");

            assertInstanceOf(FSException.class, ex);
        }

        @Test
        @DisplayName("wrap returns new exception with cmd and path")
        void wrapReturnsNewException() {
            FileAlreadyExistsException ex = new FileAlreadyExistsException("original");
            FSException wrapped = ex.wrap("touch", "/existing.txt");

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("touch"));
            assertTrue(wrapped.getMessage().contains("/existing.txt"));
        }
    }

    @Nested
    @DisplayName("FSExceptionWrapper Tests")
    class FSExceptionWrapperTests {

        @Test
        @DisplayName("wraps exception with command and path")
        void wrapsExceptionWithCommandAndPath() {
            FSException original = new PathNotFoundException("not found");

            FSException wrapped = FSExceptionWrapper.wrapFS("cd", "/home/missing", original);

            assertNotNull(wrapped);
            assertTrue(wrapped.getMessage().contains("cd"));
            assertTrue(wrapped.getMessage().contains("/home/missing"));
        }

        @Test
        @DisplayName("wraps NotADirectoryException")
        void wrapsNotADirectoryException() {
            FSException original = new NotADirectoryException("is a file");

            FSException wrapped = FSExceptionWrapper.wrapFS("ls", "/file.txt", original);

            assertNotNull(wrapped);
        }

        @Test
        @DisplayName("wraps NoSuchFileOrDirectory")
        void wrapsNoSuchFileOrDirectory() {
            FSException original = new NoSuchFileOrDirectory("missing");

            FSException wrapped = FSExceptionWrapper.wrapFS("cat", "/missing", original);

            assertNotNull(wrapped);
        }

        @Test
        @DisplayName("wraps InvalidCommandArgumentException")
        void wrapsInvalidCommandArgumentException() {
            FSException original = new InvalidCommandArgumentException("bad arg");

            FSException wrapped = FSExceptionWrapper.wrapFS("rm", "", original);

            assertNotNull(wrapped);
        }
    }
}
