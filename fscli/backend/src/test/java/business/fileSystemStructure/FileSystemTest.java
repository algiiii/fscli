package business.fileSystemStructure;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class FileSystemTest {

    private static FileSystem fileSystem;

    @BeforeAll
    static void setUp() {
        fileSystem = new FileSystem();

    }

    @Test
    void createDirectoryAbsolutePathTest() {
        // Creazione directory assolute
        fileSystem.createDirectory("/home");
        INode homeInode = fileSystem.resolvePath("/home");
        assertEquals(FSType.DIRECTORY, homeInode.getType());

        fileSystem.createDirectory("/home/lorenzo/test");
        INode testInode = fileSystem.resolvePath("/home/lorenzo/test");
        assertEquals(FSType.DIRECTORY, testInode.getType());

        fileSystem.createDirectory("/home/lorenzo/bho");
        INode bhoInode = fileSystem.resolvePath("/home/lorenzo/bho");
        assertEquals(FSType.DIRECTORY, bhoInode.getType());

        fileSystem.createDirectory("/home/figatti/test/prova/bho");
        INode lastInode = fileSystem.resolvePath("/home/figatti/test/prova/bho");
        assertEquals(FSType.DIRECTORY, lastInode.getType());
    }

    @Test
    void createFileAbsolutePathTest() {
        // Creazione file assoluti
        fileSystem.createFile("/home/text.txt");
        INode firstInode = fileSystem.resolvePath("/home/text.txt");
        assertEquals(FSType.FILE, firstInode.getType());

        fileSystem.createFile("/home/lorenzo/test/prova/bho/test.txt");
        INode secondInode = fileSystem.resolvePath("/home/lorenzo/test/prova/bho/test.txt");
        assertEquals(FSType.FILE, secondInode.getType());
    }

    @Test
    void createDirectoryRelativePathTest() {
        // Imposto la cwd su /home
        fileSystem.cd("/home");

        // Creazione directory relative
        fileSystem.createDirectory("lorenzo/relTest");
        INode relTestInode = fileSystem.resolvePath("lorenzo/relTest");
        assertEquals(FSType.DIRECTORY, relTestInode.getType());

        // Creazione directory con percorso misto "." e ".."
        fileSystem.createDirectory("./lorenzo/../lorenzo/relTest2");
        INode relTest2Inode = fileSystem.resolvePath("lorenzo/relTest2");
        assertEquals(FSType.DIRECTORY, relTest2Inode.getType());
    }

    @Test
    void createFileRelativePathTest() {
        // Imposto la cwd su /home/lorenzo
        fileSystem.cd("/home/lorenzo");

        // Creazione file relativo
        fileSystem.createFile("testfile.txt");
        INode fileInode = fileSystem.resolvePath("testfile.txt");
        assertEquals(FSType.FILE, fileInode.getType());

        // Creazione file con percorso relativo che risale alla directory padre
        fileSystem.createFile("../bho/testfile2.txt");
        INode file2Inode = fileSystem.resolvePath("../bho/testfile2.txt");
        assertEquals(FSType.FILE, file2Inode.getType());
    }

    @Test
    void mixedAbsoluteRelativeTest() {
        // Creazione directory assoluta
        fileSystem.createDirectory("/var/logs");
        INode logsInode = fileSystem.resolvePath("/var/logs");
        assertEquals(FSType.DIRECTORY, logsInode.getType());

        // Cambio cwd e creo directory relativa
        fileSystem.cd("/var");
        fileSystem.createDirectory("tmp");
        INode tmpInode = fileSystem.resolvePath("tmp");
        assertEquals(FSType.DIRECTORY, tmpInode.getType());

        // Creo file relativo alla cwd corrente
        fileSystem.createFile("tmp/log1.txt");
        INode log1Inode = fileSystem.resolvePath("tmp/log1.txt");
        assertEquals(FSType.FILE, log1Inode.getType());
    }
}
