package business.interpreter;

import exceptions.CommandNotFoundException;

import java.util.List;

public interface ICommandLineInterpreter {

    void execute(String key, List<String> args) throws CommandNotFoundException;
}
