package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import business.FileSystem.FSModule;
import com.google.inject.Guice;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.Singleton;
import org.checkerframework.checker.signature.qual.SignatureUnknown;

@Singleton
public class CommandLineModel implements ICommandLineModel {


    private final InterpreterInterface interpreterInterface;

    @Inject
    public CommandLineModel(InterpreterInterface interpreterInterface) {

        this.interpreterInterface = interpreterInterface;
    }


    @Override
    public void sendCommand(String entireCommand) {
        interpreterInterface.exectuteRequest(entireCommand);
    }
}
