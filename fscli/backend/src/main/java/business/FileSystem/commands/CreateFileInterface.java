package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(CreateFile.class)
public interface CreateFileInterface {
    void execute(String path);
}
