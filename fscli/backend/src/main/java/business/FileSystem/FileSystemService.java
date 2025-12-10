package business.FileSystem;

import business.FileSystem.dto.FileSystemDTO;
import exceptions.FSException;

import java.io.File;
import java.io.IOException;

public interface FileSystemService {

    void mkdir(String path) throws FSException;

    void touch(String path) throws FSException;

    void cd(String path) throws FSException;

    void rm(String path) throws FSException;

    void rmdir(String path) throws FSException;

    String pwd() throws FSException;

    void createHardLink(String sourcePath, String destPath) throws FSException;

    String ls(String path) throws FSException;

    void mv(String source, String dest) throws FSException;

    void createSoftLink(String sourcePath, String destPath) throws FSException;

    FileSystemDTO exportFileSystem() throws FSException;

    void saveToFile(File file) throws IOException;

    void reset();

    void loadFromFile(File file) throws IOException;

    void importFileSystem(FileSystemDTO dto);
}
