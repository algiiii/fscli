package business.FileSystem;

import com.google.inject.ImplementedBy;
import exceptions.FSException;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@ImplementedBy(DirectoryInspector.class)
public interface DirectoryInspectorInterface {
    List<String> getFileName(String path) throws FSException;
}
