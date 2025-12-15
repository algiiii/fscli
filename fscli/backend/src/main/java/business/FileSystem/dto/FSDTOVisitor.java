package business.FileSystem.dto;

import business.FileSystem.model.Directory;
import business.FileSystem.model.File;
import business.FileSystem.model.SoftLink;

public interface FSDTOVisitor<T> {
    T visit(FileDTO file);

    T visit(DirectoryDTO directory);

    T visit(SoftLinkDTO softLink);
}
