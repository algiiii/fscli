package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(ChangeDirectory.class)
public interface ChangeDirectoryInterface {
    void execute(String path);
}
