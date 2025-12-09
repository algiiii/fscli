package business.FileSystem;

import application.interpreter.Interpreter;
import application.interpreter.InterpreterInterface;
import application.parser.CommandParser;
import application.parser.CommandParserInterface;
import application.persistence.FileSystemPersistence;
import application.persistence.FileSystemPersistenceInterface;
import application.wildCards.WildCardExpander;
import application.wildCards.WildCardExpanderInterface;
import business.FileSystem.commands.*;
import business.FileSystem.core.CommandRegistry;
import business.FileSystem.core.CommandRegistryInterface;
import business.FileSystem.core.FileSystemContext;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.model.FSObject;
import business.commands.CommandExecutor;
import business.commands.CommandExecutorInterface;
import business.commands.CommandRepository;
import business.commands.ICommandRepository;
import business.commands.commandpool.*;
import business.JsonSerializerBusiness;
import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import com.google.inject.Singleton;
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

        //DATA ACCESS and SERVICES
        bind(InodeRepositoryInterface.class).to(InodeRepository.class).in(Singleton.class);
        bind(DataStoreInterface.class).to(DataStore.class).in(Singleton.class);
        bind(PathResolverService.class).to(PathResolver.class).in(Singleton.class);
        bind(InterpreterInterface.class).to(Interpreter.class).in(Singleton.class);
        bind(CommandExecutorInterface.class).to(CommandExecutor.class).in(Singleton.class);
        bind(CommandParserInterface.class).to(CommandParser.class).in(Singleton.class);
        bind(ICommandRepository.class).to(CommandRepository.class).in(Singleton.class);
        bind(WildCardExpanderInterface.class).to(WildCardExpander.class).in(Singleton.class);

        //CORE
        bind(FileSystemContextInterface.class).to(FileSystemContext.class).in(Singleton.class);
        bind(CommandRegistryInterface.class).to(CommandRegistry.class).in(Singleton.class);

        //COMANDI
        bind(ChangeDirectoryInterface.class).to(ChangeDirectory.class).in(Singleton.class);
        bind(CreateDirectoryInterface.class).to(CreateDirectory.class).in(Singleton.class);
        bind(CreateFileInterface.class).to(CreateFile.class).in(Singleton.class);
        bind(PWDInterface.class).to(PWD.class).in(Singleton.class);
        bind(CreateHardLinkInterface.class).to(CreateHardLink.class).in(Singleton.class);
        bind(CreateSoftLinkInterface.class).to(CreateSoftLink.class).in(Singleton.class);
        bind(ListContentInterface.class).to(ListContent.class).in(Singleton.class);
        bind(MoveInterface.class).to(Move.class).in(Singleton.class);
        bind(PWDInterface.class).to(PWD.class).in(Singleton.class);
        bind(RemoveDirectoryInterface.class).to(RemoveDirectory.class).in(Singleton.class);
        bind(RemoveFileInterface.class).to(RemoveFile.class).in(Singleton.class);
        //MAIN
        bind(FileSystemService.class).to(FileSystem.class).in(Singleton.class);

        //PERSISTENCE
        bind(FileSystemPersistenceInterface.class).to(FileSystemPersistence.class).in(Singleton.class);

        //JSON SERIALIZER
        bind(JsonSerializerBusiness.class).in(Singleton.class);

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
        bind(new TypeLiteral<Map<String, ICommand>>() {
        })
                .toInstance(new HashMap<>());

    }
}
