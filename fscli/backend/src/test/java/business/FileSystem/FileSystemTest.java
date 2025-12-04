package business.FileSystem;

import static org.junit.jupiter.api.Assertions.*;


import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FileSystemTest {

    private FileSystem fileSystem;
    private Injector injector;

    @BeforeEach
    void setUp() {
        injector = Guice.createInjector(new FSModule());
        fileSystem = injector.getInstance(FileSystem.class);

    }

    @Test
    void createDirectoryAbsolutePathTest() {
        // Creazione directory assolute
        fileSystem.createDirectory("/home");
        Inode homeInode = fileSystem.resolvePath("/home");
        assertEquals(FSType.DIRECTORY, homeInode.getType());
        fileSystem.createDirectory("/home/lorenzo");
        fileSystem.createDirectory("/home/lorenzo/test");
        Inode testInode = fileSystem.resolvePath("/home/lorenzo/test");
        assertEquals(FSType.DIRECTORY, testInode.getType());

        fileSystem.createDirectory("/home/lorenzo/bho");
        Inode bhoInode = fileSystem.resolvePath("/home/lorenzo/bho");
        assertEquals(FSType.DIRECTORY, bhoInode.getType());

    }

    @Test
    void createFileAbsolutePathTest() {
        // Creazione file assoluti
        fileSystem.createDirectory("/home");
        fileSystem.createFile("/home/text.txt");
        Inode firstInode = fileSystem.resolvePath("/home/text.txt");
        assertEquals(FSType.FILE, firstInode.getType());


    }

    @Test
    void createDirectoryRelativePathTest() {
        fileSystem.createDirectory("home"); //mkdir home
        // Imposto la cwd su /home
        fileSystem.cd("/home");
        fileSystem.createDirectory("lorenzo");
        // Creazione directory relative
        fileSystem.createDirectory("lorenzo/relTest");
        Inode relTestInode = fileSystem.resolvePath("lorenzo/relTest");
        assertEquals(FSType.DIRECTORY, relTestInode.getType());

        // Creazione directory con percorso misto "." e ".."
        fileSystem.createDirectory("./lorenzo/../lorenzo/relTest2");
        Inode relTest2Inode = fileSystem.resolvePath("lorenzo/relTest2");
        assertEquals(FSType.DIRECTORY, relTest2Inode.getType());
        fileSystem.cd("/home/lorenzo");
        fileSystem.createDirectory("bho");
        Inode testInode = fileSystem.resolvePath("/home/lorenzo/bho");
        assertEquals(FSType.DIRECTORY, testInode.getType());


    }

    @Test
    void createFileRelativePathTest() {
        // Imposto la cwd su /home/lorenzo
        fileSystem.createDirectory("/home");
        fileSystem.cd("/home");
        fileSystem.createDirectory("./lorenzo");
        fileSystem.cd("/home/lorenzo");

        // Creazione file relativo
        fileSystem.createFile("testfile.txt");
        Inode fileInode = fileSystem.resolvePath("testfile.txt");
        assertEquals(FSType.FILE, fileInode.getType());

        fileSystem.createDirectory("/home/bho");
        fileSystem.createFile("../bho/testfile2.txt");
        Inode file2Inode = fileSystem.resolvePath("../bho/testfile2.txt");
        assertEquals(FSType.FILE, file2Inode.getType());
    }

    @Test
    void mixedAbsoluteRelativeTest() {
        // Creazione directory assoluta
        fileSystem.createDirectory("/var");

        fileSystem.createDirectory("/var/logs");
        Inode logsInode = fileSystem.resolvePath("/var/logs");
        assertEquals(FSType.DIRECTORY, logsInode.getType());

        // Cambio cwd e creo directory relativa
        fileSystem.cd("/var");
        fileSystem.createDirectory("tmp");
        Inode tmpInode = fileSystem.resolvePath("tmp");
        assertEquals(FSType.DIRECTORY, tmpInode.getType());

        // Creo file relativo alla cwd corrente
        fileSystem.createFile("tmp/log1.txt");
        Inode log1Inode = fileSystem.resolvePath("tmp/log1.txt");
        assertEquals(FSType.FILE, log1Inode.getType());
    }

    @Test
    void removeFileTest() {

        fileSystem.createDirectory("/home");
        fileSystem.createDirectory("/home/test");
        fileSystem.createFile("/home/file.txt");
        fileSystem.rm("/home/file.txt");
        assertNull(fileSystem.resolvePath("/home/file.txt"));

    }

    @Test
    void removeDirectory() {
        fileSystem.createDirectory("/home");
        fileSystem.createDirectory("/home/test");
        fileSystem.rmdir("/home/test");
        assertNull(fileSystem.resolvePath("/home/test"));
        fileSystem.cd("/home");
        fileSystem.createDirectory("prova");
        fileSystem.cd("prova");
        fileSystem.createDirectory("bho");
        fileSystem.rmdir("bho");
        assertNull(fileSystem.resolvePath("/home/prova/bho"));


    }

    @Test
    void pwdTest() {
        fileSystem.createDirectory("/home");
        fileSystem.cd("home");
        assertEquals("/home", fileSystem.pwd());
        fileSystem.createDirectory("ciao");
        fileSystem.cd("ciao");
        assertEquals("/home/ciao", fileSystem.pwd());
    }


}
