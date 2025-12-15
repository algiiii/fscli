package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(PWD.class)
public interface PWDInterface {
    String execute() throws FSException;
}
