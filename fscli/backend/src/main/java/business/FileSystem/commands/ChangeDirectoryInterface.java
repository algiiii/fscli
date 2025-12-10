package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(ChangeDirectory.class)
public interface ChangeDirectoryInterface {
    void execute(String path) throws FSException;
}
