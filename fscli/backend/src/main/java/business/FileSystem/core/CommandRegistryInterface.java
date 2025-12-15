package business.FileSystem.core;

import business.commands.CommandRepository;
import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(CommandRegistry.class)
public interface CommandRegistryInterface {

    void cd(String path) throws FSException;

    void mkdir(String path) throws FSException;

    void touch(String path) throws FSException;

    String pwd(String path) throws FSException;

    void rmdir(String path) throws FSException;

    void rm(String path) throws FSException;

    void createHardLink(String sourcePath, String destPath) throws FSException;

    String ls(String path) throws FSException;

    void mv(String source, String dest) throws FSException;

    void createSoftLink(String source, String dest) throws FSException;

    String lsInode(String path) throws FSException;

}
