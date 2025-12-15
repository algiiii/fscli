package business.serialization;

import business.FileSystem.dto.*;
import business.FileSystem.model.*;
import com.google.inject.Singleton;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//classe che implementa la logica di persistenza vera e propria
@Singleton
public class FileSystemMapper implements FileSystemMapperInterface, FsVisitor<FSObjectDTO>, FSDTOVisitor<FSObject> {


    @Override
    public FileSystemDTO toFileSystemDTO(int rootId, int cwd, Map<Integer, Inode> inodes, Map<Integer, FSObject> dataStore) {
        Map<Integer, InodeDTO> inodeDTOs = new HashMap<>();
        inodes.forEach((id, inode) -> inodeDTOs.put(id, new InodeDTO(inode.getId(), inode.getType(), inode.getLinkCount())));

        // Converti DataStore (QUI USIAMO IL PATTERN VISITOR)
        Map<Integer, FSObjectDTO> dataStoreDTOs = new HashMap<>();
        dataStore.forEach((id, obj) -> {
            // obj.accept(this) chiamerà automaticamente il metodo visit() corretto qui sotto
            dataStoreDTOs.put(id, obj.accept(this));
        });

        return new FileSystemDTO(rootId, cwd, Inode.getGeneralId(), inodeDTOs, dataStoreDTOs);
    }

    @Override
    public Map<Integer, FSObject> toModelDataStore(Map<Integer, FSObjectDTO> dtos) {
        Map<Integer, FSObject> result = new HashMap<>();
        dtos.forEach((id, dto) -> {
            // dto.accept(this) chiamerà automaticamente il metodo visit() corretto (DTO -> Model)
            result.put(id, dto.accept(this));
        });
        return result;
    }

    @Override
    public Map<Integer, Inode> toModelInodes(Map<Integer, InodeDTO> dtos) {
        Map<Integer, Inode> result = new HashMap<>();
        dtos.forEach((id, dto) -> result.put(id, new Inode(dto.getId(), dto.getType(), dto.getLinkCount())));
        return result;
    }
    //modello -> DTO

    @Override
    public FSObjectDTO visit(File file) {
        return new FileDTO(file.getName(), file.getExtension());
    }

    @Override
    public FSObjectDTO visit(Directory directory) {
        DirectoryDTO dto = new DirectoryDTO();
        dto.setName(directory.getName());

        List<DirectoryEntryDTO> entryDTOs = new ArrayList<>();
        for (DirectoryEntry entry : directory.getEntries()) {
            entryDTOs.add(new DirectoryEntryDTO(entry.inodeId(), entry.name()));
        }
        dto.setEntries(entryDTOs);

        return dto;
    }

    @Override
    public FSObjectDTO visit(SoftLink softLink) {
        return new SoftLinkDTO(softLink.getName(), softLink.getTargetPath());
    }


    @Override
    public FSObject visit(FileDTO file) {
        return new File(file.getName(), file.getExtension());
    }

    @Override
    public FSObject visit(DirectoryDTO directory) {
        Directory dir = new Directory(directory.getName());

        // Ricostruiamo i collegamenti ai figli
        if (directory.getEntries() != null) {
            for (DirectoryEntryDTO entryDTO : directory.getEntries()) {
                dir.addNewEntry(entryDTO.getName(), entryDTO.getInodeId());
            }
        }
        return dir;
    }

    @Override
    public FSObject visit(SoftLinkDTO softLink) {
        return new SoftLink(softLink.getName(), softLink.getTargetPath());
    }
}

