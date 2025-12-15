package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(CreateSoftLink.class)
public interface CreateSoftLinkInterface {

    void execute(String target, String linkPositionPath) throws FSException;
}
