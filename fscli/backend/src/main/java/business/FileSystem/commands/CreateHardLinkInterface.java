package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(CreateHardLink.class)
public interface CreateHardLinkInterface {
    void execute(String sourcePath, String destPath) throws FSException;
}
