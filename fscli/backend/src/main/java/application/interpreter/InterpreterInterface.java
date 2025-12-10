package application.interpreter;

import com.google.inject.ImplementedBy;

@ImplementedBy(Interpreter.class)
public interface InterpreterInterface {

    void exectuteRequest(String rawCommand);

    void addErrorObserver(ErrorObserver observer);

}
