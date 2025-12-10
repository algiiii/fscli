package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(ListContent.class)
public interface ListContentInterface {
    String execute(String path) throws FSException;
}
