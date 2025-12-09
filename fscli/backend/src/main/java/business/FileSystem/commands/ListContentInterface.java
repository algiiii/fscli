package business.FileSystem.commands;

import com.google.inject.ImplementedBy;

@ImplementedBy(ListContent.class)
public interface ListContentInterface {
    String execute(String path);
}
