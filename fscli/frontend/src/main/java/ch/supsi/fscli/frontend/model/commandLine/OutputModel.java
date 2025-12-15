package ch.supsi.fscli.frontend.model.commandLine;

import com.google.inject.Singleton;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

@Singleton
public class OutputModel implements IOutputModel {
    //Property implementano il path observer, avvisano chiunque ascolti che il loro valore sta cambiando
    private final SimpleStringProperty lastOutput = new SimpleStringProperty("");
    //il cambio di questo trigger fa scattare .clear e pulisce.
    private final BooleanProperty clearTrigger = new SimpleBooleanProperty(false);

    @Override
    public void printResult(String text) {
        // Trucco per forzare l'aggiornamento anche se il testo è identico al precedente
        this.lastOutput.set(null);
        this.lastOutput.set(text);
    }

    @Override
    public StringProperty lastOutputProperty() {
        return lastOutput;
    }

    @Override
    public void clear() {
        this.clearTrigger.set(!this.clearTrigger.get());
    }

    @Override
    public BooleanProperty clearProperty() {
        return clearTrigger;
    }
}
