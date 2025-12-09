package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(RemoveFile.class)
public interface RemoveFileInterface {
    void execute(String path);
}
