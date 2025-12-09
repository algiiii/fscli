package business.FileSystem;

import business.FileSystem.core.CommandRegistryInterface;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.dto.FileSystemDTO;
import business.FileSystem.dto.FileSystemMapper;
import business.FileSystem.model.*;
import business.JsonSerializerBusiness;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.io.File;
import java.io.IOException;
import java.util.Map;

@Singleton
public class FileSystem implements FileSystemService {

    private final CommandRegistryInterface commands;
    private final FileSystemContextInterface context;
    private final InodeRepositoryInterface inodeRepo;
    private final DataStoreInterface dataStore;
    private final PathResolverService pathResolver;
    private final JsonSerializerBusiness jsonSerializer;

    @Inject
    public FileSystem(CommandRegistryInterface commands, FileSystemContextInterface context, InodeRepositoryInterface inodeRepo, DataStoreInterface dataStore, PathResolverService pathResolver, JsonSerializerBusiness jsonSerializer) {
        this.commands = commands;
        this.context = context;
        this.inodeRepo = inodeRepo;
        this.dataStore = dataStore;
        this.pathResolver = pathResolver;
        this.jsonSerializer = jsonSerializer;
        initializeFileSystem();
    }

    private void initializeFileSystem() {
        Inode rootInode = new Inode(FSType.DIRECTORY);
        context.setRootInode(rootInode.getId());
        Directory root = new Directory("/");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeRepo.add(rootInode);
        dataStore.add(context.getRootInode(), root);
        context.setCwd(context.getRootInode());
        pathResolver.setRootInodeId(context.getRootInode());
    }

    @Override
    public void mkdir(String path) {
        commands.mkdir(path);
    }

    @Override
    public void touch(String path) {
        commands.touch(path);
    }

    @Override
    public void cd(String path) {
        commands.cd(path);
    }

    @Override
    public void rm(String path) {
        commands.rm(path);
    }

    @Override
    public void rmdir(String path) {
        commands.rmdir(path);
    }

    @Override
    public String pwd() {
        return commands.pwd(null);
    }

    @Override
    public void createHardLink(String sourcePath, String destPath) {
        commands.createHardLink(sourcePath, destPath);
    }

    @Override
    public String ls(String path) {
        return commands.ls(path);
    }

    @Override
    public void mv(String source, String dest) {
        commands.mv(source, dest);
    }

    @Override
    public void createSoftLink(String sourcePath, String destPath) {
        commands.createSoftLink(sourcePath, destPath);
    }

    @Override
    public FileSystemDTO exportFileSystem() {
        return FileSystemMapper.toFileSystemDTO(
                context.getRootInode(),
                context.getCwd(),
                inodeRepo.getAll(),
                dataStore.getAll()
        );
    }

    @Override
    public void saveToFile(File file) throws IOException {
        FileSystemDTO dto = exportFileSystem();
        jsonSerializer.saveToFile(dto, file);
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        FileSystemDTO dto = jsonSerializer.loadFromFile(file);
        importFileSystem(dto);
    }

    @Override
    public void importFileSystem(FileSystemDTO dto) {
        inodeRepo.clear();
        dataStore.clear();

        Map<Integer, Inode> inodes = FileSystemMapper.toInodeMap(dto.getInodes());
        for (Map.Entry<Integer, Inode> entry : inodes.entrySet()) {
            inodeRepo.add(entry.getValue());
        }

        Map<Integer, FSObject> fsObjects = FileSystemMapper.toFSObjectMap(dto.getDataStore());
        for (Map.Entry<Integer, FSObject> entry : fsObjects.entrySet()) {
            dataStore.add(entry.getKey(), entry.getValue());
        }

        context.setRootInode(dto.getRootInodeId());
        context.setCwd(dto.getCurrentWorkingDirectory());
        pathResolver.setRootInodeId(dto.getRootInodeId());
        Inode.setGeneralId(dto.getNextInodeId());
    }

    @Override
    public void reset() {
        inodeRepo.clear();
        dataStore.clear();
        Inode.setGeneralId(0);
        initializeFileSystem();
    }
}
