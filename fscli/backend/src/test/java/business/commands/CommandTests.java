package business.commands;

import application.interpreter.CommandLineInterpreterApplicationInterface;
import business.FileSystem.FSModule;
import business.FileSystem.FileSystem;
import business.FileSystem.FileSystemService;
import com.google.inject.Guice;
import com.google.inject.Injector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CommandTests {
    private Injector injector;
    private FileSystemService fileSystem;
    private ICommandParser commandParser;

    private CommandLineInterpreterApplicationInterface cliai;

    @BeforeEach
    void initialize() {
        injector = Guice.createInjector(new FSModule());
        fileSystem = injector.getInstance(FileSystem.class);
        commandParser = injector.getInstance(CommandParser.class);
        cliai = injector.getInstance(CommandLineInterpreterApplicationInterface.class);
    }

    @Test
    public void basicMkdirTest() {
        String toBeParsed = "mkdir cartella";

        cliai.execute(toBeParsed);

        fileSystem.cd("cartella");
        fileSystem.cd("..");
    }

    @Test
    public void basicCdTest() {
        String toBeParsed = "cd cartella";

        basicMkdirTest();

        cliai.execute(toBeParsed);
        
        fileSystem.cd("..");

    }
}
