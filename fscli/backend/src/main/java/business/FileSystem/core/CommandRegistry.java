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

    @Inject
    public CommandRegistry(ChangeDirectoryInterface cd, CreateDirectoryInterface mkdir, CreateFileInterface touch, PWDInterface pwd, RemoveDirectoryInterface rmdir, RemoveFileInterface rm) {
        this.cd = cd;
        this.mkdir = mkdir;
        this.touch = touch;
        this.pwd = pwd;
        this.rmdir = rmdir;
        this.rm = rm;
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
}
