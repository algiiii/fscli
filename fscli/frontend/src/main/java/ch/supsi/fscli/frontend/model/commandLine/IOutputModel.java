package ch.supsi.fscli.frontend.model.commandLine;

import com.google.inject.ImplementedBy;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;

@ImplementedBy(OutputModel.class)
public interface IOutputModel {
    void printResult(String text);

    StringProperty lastOutputProperty();

    void clear();

    BooleanProperty clearProperty();
}
