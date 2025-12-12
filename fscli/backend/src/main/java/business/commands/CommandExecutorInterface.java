package business.commands;

import com.google.inject.ImplementedBy;
import exceptions.CommandNotFoundException;
import exceptions.FSException;

import java.util.List;

@ImplementedBy(CommandExecutor.class)
public interface CommandExecutorInterface {

    String execute(List<String> argouments) throws FSException, CommandNotFoundException;


}
