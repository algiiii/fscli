package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(CreateSoftLink.class)
public interface CreateSoftLinkInterface {

    void execute(String target, String linkPositionPath);
}
