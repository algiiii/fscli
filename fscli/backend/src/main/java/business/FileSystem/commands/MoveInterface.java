package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(Move.class)
public interface MoveInterface {
    void execute(String sourcePath, String destPath);
}
