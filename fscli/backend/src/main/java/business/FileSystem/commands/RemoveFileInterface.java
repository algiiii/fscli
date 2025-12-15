package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(RemoveFile.class)
public interface RemoveFileInterface {
    void execute(String path) throws FSException;
}
