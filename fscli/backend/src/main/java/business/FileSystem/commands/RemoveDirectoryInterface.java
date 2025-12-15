package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(RemoveDirectory.class)
public interface RemoveDirectoryInterface {
    void execute(String path) throws FSException;
}
