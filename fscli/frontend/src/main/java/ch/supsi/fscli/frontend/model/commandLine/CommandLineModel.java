package ch.supsi.fscli.frontend.model.commandLine;

import application.interpreter.InterpreterInterface;
import ch.supsi.fscli.frontend.controller.persistence.IPersistenceController;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Set;

@Singleton
public class CommandLineModel implements ICommandLineModel {

    private final InterpreterInterface commandLineApplication;
    private final IOutputModel outputModel;
    private final IPersistenceController persistenceController;

    // Commands that don't modify the filesystem
    private static final Set<String> READ_ONLY_COMMANDS = Set.of("ls", "pwd", "help", "clear");

    @Inject
    public CommandLineModel(InterpreterInterface interpreterInterface, 
                           IOutputModel outputModel,
                           IPersistenceController persistenceController) {
        this.commandLineApplication = interpreterInterface;
        this.outputModel = outputModel;
        this.persistenceController = persistenceController;
    }

    @Override
    public void sendCommand(String entireCommand) {
        String result = commandLineApplication.executeRequest(entireCommand);
        
        if (result != null && !result.isEmpty())
            outputModel.printResult(result);
        if (result.equals("__CLEAR__"))
            outputModel.clear();

        // Mark as modified if command could have changed the filesystem
        String commandName = extractCommandName(entireCommand);
        if (!READ_ONLY_COMMANDS.contains(commandName) && !entireCommand.trim().isEmpty()) {
            persistenceController.markAsModified();
        }
    }

    private String extractCommandName(String entireCommand) {
        if (entireCommand == null || entireCommand.trim().isEmpty()) {
            return "";
        }
        String[] parts = entireCommand.trim().split("\\s+");
        return parts.length > 0 ? parts[0].toLowerCase() : "";
    }
}
