package business.FileSystem.commands;

import com.google.inject.ImplementedBy;
import exceptions.FSException;

@ImplementedBy(ListContentInode.class)
public interface ListContentInodeInterface {
    String execute(String path) throws FSException;
}
