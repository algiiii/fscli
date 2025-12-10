package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(CreateFile.class)
public interface CreateFileInterface {
    void execute(String path) throws FSException;
}
