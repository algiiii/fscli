package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(CreateHardLink.class)
public interface CreateHardLinkInterface {
    void execute(String sourcePath, String destPath);
}
