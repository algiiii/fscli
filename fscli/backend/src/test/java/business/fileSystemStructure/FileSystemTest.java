package business.fileSystemStructure;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FileSystemTest {
    private static FileSystem fileSystem;

    @BeforeAll
    static void setUp() {
        fileSystem = new FileSystem();
    }


    @Test
    void createDirectoryTest() {
        fileSystem.createDirectory("/home");
        INode homeInode = fileSystem.resolvePath("/home");
        assertEquals(FSType.DIRECTORY, homeInode.getType());

        fileSystem.createDirectory("/home/lorenzo/test");
        INode testInode = fileSystem.resolvePath("/home/lorenzo/test");
        assertEquals(FSType.DIRECTORY, testInode.getType());
        //per vedere se mantiene la struttura
        fileSystem.createDirectory("/home/lorenzo/bho");
        INode bhoInode = fileSystem.resolvePath("/home/lorenzo/bho");
        assertEquals(FSType.DIRECTORY, bhoInode.getType());


        fileSystem.createDirectory("/home/figatti/test/prova/bho");
        INode lastInode = fileSystem.resolvePath("/home/figatti/test/prova/bho");
        assertEquals(FSType.DIRECTORY, lastInode.getType());


    }


    @Test
    void createFileTest() {
        fileSystem.createFile("/home/text.txt");
        INode firstInode = fileSystem.resolvePath("/home/text.txt");
        assertEquals(FSType.FILE, firstInode.getType());

        fileSystem.createFile("/home/Lorenzo/test/prova/bho/test.txt");
        INode secondInode = fileSystem.resolvePath("/home/Lorenzo/test/prova/bho/test.txt");
        assertEquals(FSType.FILE, secondInode.getType());

    }
}
