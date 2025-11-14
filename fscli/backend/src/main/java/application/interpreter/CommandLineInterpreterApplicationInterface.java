package application.interpreter;

import business.interpreter.CommandLineInterpreter;

public class CommandLineInterpreterApplicationInterface {

    public static CommandLineInterpreterApplicationInterface myself;

    private CommandLineInterpreter interpreter;

    public static CommandLineInterpreterApplicationInterface getInstance() {
        if (myself == null)
            myself = new CommandLineInterpreterApplicationInterface();
        return myself;
    }

    private CommandLineInterpreterApplicationInterface() {
        this.interpreter = CommandLineInterpreter.getInstance();
    }

    //poi diventerà parse ed execute separato
    //così da avere SOC
    public void parse(String command) {
        interpreter.execute(command);
    }
}
