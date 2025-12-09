package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(RemoveDirectory.class)
public interface RemoveDirectoryInterface {
    void execute(String path);
}
