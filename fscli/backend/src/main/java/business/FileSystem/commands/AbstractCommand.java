package business.FileSystem.commands;

import business.FileSystem.PathResolverService;
import business.FileSystem.core.FileSystemContextInterface;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import jakarta.inject.Inject;


public abstract class AbstractCommand {
    @Inject
    protected InodeRepositoryInterface inodeRepo;
    @Inject
    protected DataStoreInterface dataStore;
    @Inject
    protected PathResolverService pathResolver;
    @Inject
    protected FileSystemContextInterface context;
}
