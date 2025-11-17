
package business.fileSystemStructure;

import java.time.LocalDateTime;

public abstract class FSObject {
    private String name;
    private LocalDateTime creationDate;
    private LocalDateTime modificationDate;
    private INodeInterface inode;


}
