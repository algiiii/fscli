package application.interpreter;

import com.google.inject.ImplementedBy;

@ImplementedBy(Interpreter.class)
public interface InterpreterInterface {

    String executeRequest(String rawCommand);


}
