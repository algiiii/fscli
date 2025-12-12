package application.interpreter;

import com.google.inject.ImplementedBy;

@ImplementedBy(Interpreter.class)
public interface InterpreterInterface {

    String exectuteRequest(String rawCommand);

    void addErrorObserver(ErrorObserver observer);

}
