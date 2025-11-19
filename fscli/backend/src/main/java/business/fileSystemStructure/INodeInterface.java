package business.fileSystemStructure;

import java.time.LocalDateTime;

public interface INodeInterface {
    void setModificationDate(final LocalDateTime newDate);

    LocalDateTime getModificationDate();

    LocalDateTime getCreationDate();

    void incrementLinkCount();


}
