package business.serialization;

import business.FileSystem.core.FileSystemContextInterface;
import business.FileSystem.dto.FileSystemDTO;
import business.FileSystem.model.Directory;
import business.FileSystem.model.FSType;
import business.FileSystem.model.Inode;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import dataaccess.fileSystem.DataStoreInterface;
import dataaccess.fileSystem.InodeRepositoryInterface;

@Singleton
public class FileSystemSnapshot implements FileSystemSnapshotInterface {
    private final InodeRepositoryInterface inodeRepo;
    private final DataStoreInterface dataStore;
    private final FileSystemContextInterface context;
    private final FileSystemMapperInterface mapper;

    @Inject
    public FileSystemSnapshot(InodeRepositoryInterface inodeRepo, DataStoreInterface dataStore, FileSystemContextInterface context, FileSystemMapperInterface mapper) {
        this.inodeRepo = inodeRepo;
        this.dataStore = dataStore;
        this.context = context;
        this.mapper = mapper;
    }

    @Override
    public FileSystemDTO createSnapshot() {
        FileSystemDTO dto = mapper.toFileSystemDTO(
                context.getRootInode(),
                context.getCwd(),
                inodeRepo.getAll(),
                dataStore.getAll()
        );
        dto.setNextInodeId(Inode.getGeneralId());
        return dto;
    }

    @Override
    public void restoreSnapshot(FileSystemDTO dto) {
        inodeRepo.clear();
        dataStore.clear();
        mapper.toModelInodes(dto.getInodes()).values().forEach(inodeRepo::add);
        mapper.toModelDataStore(dto.getDataStore()).forEach(dataStore::add);
        context.setRootInode(dto.getRootInodeId());
        context.setCwd(dto.getCurrentWorkingDirectory());
        Inode.setGeneralId(dto.getNextInodeId());
    }

    @Override
    public void resetToEmpty() {
        // Clear all existing data
        inodeRepo.clear();
        dataStore.clear();
        Inode.setGeneralId(0);

        // Create fresh root filesystem
        Inode rootInode = new Inode(FSType.DIRECTORY);
        context.setRootInode(rootInode.getId());
        Directory root = new Directory("/");
        root.addNewEntry(".", rootInode.getId());
        root.addNewEntry("..", rootInode.getId());
        inodeRepo.add(rootInode);
        dataStore.add(context.getRootInode(), root);
        context.setCwd(context.getRootInode());
    }
}
