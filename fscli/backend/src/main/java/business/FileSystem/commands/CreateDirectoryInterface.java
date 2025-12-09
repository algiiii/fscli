package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(CreateDirectory.class)
public interface CreateDirectoryInterface {
    void execute(String path);
}
