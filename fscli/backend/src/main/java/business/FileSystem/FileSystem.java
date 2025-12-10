package business.FileSystem;

import business.FileSystem.core.CommandRegistryInterface;
import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.dto.FileSystemDTO;
import business.FileSystem.dto.FileSystemMapper;
import business.FileSystem.model.*;
import business.JsonSerializerBusiness;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;
import exceptions.FSException;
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

    @Inject
    public FileSystem(CommandRegistryInterface commands, FileSystemContextInterface context, InodeRepositoryInterface inodeRepo, DataStoreInterface dataStore, PathResolverService pathResolver) {
        this.commands = commands;
        this.context = context;
        this.inodeRepo = inodeRepo;
        this.dataStore = dataStore;
        this.pathResolver = pathResolver;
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
    public void mkdir(String path) throws FSException {
        commands.mkdir(path);
    }

    @Override
    public void touch(String path) throws FSException {
        commands.touch(path);
    }

    @Override
    public void cd(String path) throws FSException {
        commands.cd(path);
    }

    @Override
    public void rm(String path) throws FSException {
        commands.rm(path);
    }

    @Override
    public void rmdir(String path) throws FSException {
        commands.rmdir(path);
    }

    @Override
    public String pwd() throws FSException {
        return commands.pwd(null);
    }

    @Override
    public void createHardLink(String sourcePath, String destPath) throws FSException {
        commands.createHardLink(sourcePath, destPath);
    }

    @Override
    public String ls(String path) throws FSException {
        return commands.ls(path);
    }

    @Override
    public void mv(String source, String dest) throws FSException {
        commands.mv(source, dest);
    }

    @Override
    public void createSoftLink(String sourcePath, String destPath) throws FSException {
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
        JsonSerializerBusiness.getInstance().saveToFile(dto, file);
    }

    @Override
    public void loadFromFile(File file) throws IOException {
        FileSystemDTO dto = JsonSerializerBusiness.getInstance().loadFromFile(file);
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
