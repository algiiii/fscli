package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.ErrorObserver;
import application.interpreter.InterpreterInterface;
import com.google.inject.Singleton;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

@Singleton
public class ErrorModel implements ErrorObserver, IModelError {
    private final StringProperty lastError = new SimpleStringProperty("");

    public ErrorModel(InterpreterInterface interpreterInterface) {
        interpreterInterface.addErrorObserver(this);
    }

    @Override
    public void onError(String message) {
        Platform.runLater(() -> lastError.set(message));
    }

    @Override
    public StringProperty lastErrorProperty() {
        return lastError;
    }
}
