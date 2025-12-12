package business.FileSystem.core;

import business.FileSystem.commands.*;
import exceptions.FSException;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class CommandRegistry implements CommandRegistryInterface {
    private final ChangeDirectoryInterface cd;
    private final CreateDirectoryInterface mkdir;
    private final CreateFileInterface touch;
    private final PWDInterface pwd;
    private final RemoveDirectoryInterface rmdir;
    private final RemoveFileInterface rm;
    private final CreateHardLinkInterface hardLink;
    private final ListContentInterface ls;
    private final ListContentInodeInterface lsInode;
    private final MoveInterface mv;
    private final CreateSoftLinkInterface softLink;

    @Inject
    public CommandRegistry(ChangeDirectoryInterface cd, CreateDirectoryInterface mkdir, CreateFileInterface touch, PWDInterface pwd, RemoveDirectoryInterface rmdir, RemoveFileInterface rm, CreateHardLinkInterface hardLink, ListContentInterface ls, ListContentInodeInterface lsInode, MoveInterface mv, CreateSoftLinkInterface softLink) {
        this.cd = cd;
        this.mkdir = mkdir;
        this.touch = touch;
        this.pwd = pwd;
        this.rmdir = rmdir;
        this.rm = rm;
        this.hardLink = hardLink;
        this.ls = ls;
        this.lsInode = lsInode;
        this.mv = mv;
        this.softLink = softLink;
    }


    @Override
    public void cd(String path) throws FSException {
        cd.execute(path);
    }

    @Override
    public void mkdir(String path) throws FSException {
        mkdir.execute(path);
    }

    @Override
    public void touch(String path) throws FSException {
        touch.execute(path);
    }

    @Override
    public String pwd(String path) throws FSException {
        return pwd.execute();
    }

    @Override
    public void rmdir(String path) throws FSException {
        rmdir.execute(path);
    }

    @Override
    public void rm(String path) throws FSException {
        rm.execute(path);
    }

    @Override
    public void createHardLink(String sourcePath, String destPath) throws FSException {
        hardLink.execute(sourcePath, destPath);
    }

    @Override
    public String ls(String path) throws FSException {
        return ls.execute(path);
    }

    @Override
    public void mv(String source, String dest) throws FSException {
        mv.execute(source, dest);
    }

    @Override
    public void createSoftLink(String source, String dest) throws FSException {
        softLink.execute(source, dest);
    }

    @Override
    public String lsInode(String path) throws FSException {
        return lsInode.execute(path);
    }
}
