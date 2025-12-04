package business.FileSystem;

import business.FileSystem.model.FSObject;
import business.FileSystem.model.InodeTable;
import business.commands.CommandParser;
import business.commands.CommandRepository;
import business.commands.ICommandParser;
import business.commands.ICommandRepository;
import business.commands.commandpool.*;
import business.interpreter.CommandLineInterpreter;
import business.interpreter.ICommandLineInterpreter;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import com.google.inject.TypeLiteral;
import dataaccess.fileSystem.DataStore;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepository;
import dataaccess.fileSystem.InodeRepositoryInterface;

import java.util.HashMap;
import java.util.Map;

public class FSModule extends AbstractModule {
    @Override
    protected void configure() {

        bind(InodeRepositoryInterface.class)
                .to(InodeRepository.class)
                .in(Scopes.SINGLETON);

        bind(DataStoreInterface.class)
                .to(DataStore.class)
                .in(Scopes.SINGLETON);

        bind(PathResolverService.class)
                .to(PathResolver.class)
                .in(Scopes.SINGLETON);

        bind(FileSystemService.class)
                .to(FileSystem.class)
                .in(Scopes.SINGLETON);

        bind(ICommandParser.class)
                .to(CommandParser.class)
                .in(Scopes.SINGLETON);

        bind(ICommandLineInterpreter.class)
                .to(CommandLineInterpreter.class)
                .in(Scopes.SINGLETON);

        bind(ICommandRepository.class)
                .to(CommandRepository.class)
                .in(Scopes.SINGLETON);

        bind(ICommandRepository.class)
                .to(CommandRepository.class)
                .in(Scopes.SINGLETON);

        //all commands
        bind(CdCommand.class).in(Scopes.SINGLETON);
        bind(ClearCommand.class).in(Scopes.SINGLETON);
        bind(HelpCommand.class).in(Scopes.SINGLETON);
        bind(LnCommand.class).in(Scopes.SINGLETON);
        bind(LsCommand.class).in(Scopes.SINGLETON);
        bind(MvCommand.class).in(Scopes.SINGLETON);
        bind(PwdCommand.class).in(Scopes.SINGLETON);
        bind(RmCommand.class).in(Scopes.SINGLETON);
        bind(RmdirCommand.class).in(Scopes.SINGLETON);
        bind(TouchCommand.class).in(Scopes.SINGLETON);
        bind(MkdirCommand.class).in(Scopes.SINGLETON);

        // Questo è fondamentale: bind esplicito della mappa
        bind(new TypeLiteral<Map<Integer, FSObject>>() {
        })
                .toInstance(new HashMap<>());
    }
}
