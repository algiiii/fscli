package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(PWD.class)
public interface PWDInterface {
    String execute();
}
