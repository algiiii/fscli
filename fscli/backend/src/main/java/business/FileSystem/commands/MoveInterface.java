package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(Move.class)
public interface MoveInterface {
    void execute(String sourcePath, String destPath) throws FSException;
}
