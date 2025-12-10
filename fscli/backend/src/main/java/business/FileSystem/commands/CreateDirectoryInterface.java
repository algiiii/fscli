package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(CreateDirectory.class)
public interface CreateDirectoryInterface {
    void execute(String path) throws FSException;
}
