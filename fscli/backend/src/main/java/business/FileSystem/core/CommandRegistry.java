package business.FileSystem.core;

import business.FileSystem.commands.*;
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
    private final MoveInterface mv;
    private final CreateSoftLinkInterface softLink;

    @Inject
    public CommandRegistry(ChangeDirectoryInterface cd, CreateDirectoryInterface mkdir, CreateFileInterface touch, PWDInterface pwd, RemoveDirectoryInterface rmdir, RemoveFileInterface rm, CreateHardLinkInterface hardLink, ListContentInterface ls, MoveInterface mv, CreateSoftLinkInterface softLink) {
        this.cd = cd;
        this.mkdir = mkdir;
        this.touch = touch;
        this.pwd = pwd;
        this.rmdir = rmdir;
        this.rm = rm;
        this.hardLink = hardLink;
        this.ls = ls;
        this.mv = mv;
        this.softLink = softLink;
    }


    @Override
    public void cd(String path) {
        cd.execute(path);
    }

    @Override
    public void mkdir(String path) {
        mkdir.execute(path);
    }

    @Override
    public void touch(String path) {
        touch.execute(path);
    }

    @Override
    public String pwd(String path) {
        return pwd.execute();
    }

    @Override
    public void rmdir(String path) {
        rmdir.execute(path);
    }

    @Override
    public void rm(String path) {
        rm.execute(path);
    }

    @Override
    public void createHardLink(String sourcePath, String destPath) {
        hardLink.execute(sourcePath, destPath);
    }

    @Override
    public String ls(String path) {
        return ls.execute(path);
    }

    @Override
    public void mv(String source, String dest) {
        mv.execute(source, dest);
    }

    @Override
    public void createSoftLink(String source, String dest) {
        softLink.execute(source, dest);
    }
}
