package business.commands;

import com.google.inject.ImplementedBy;

import java.util.List;

@ImplementedBy(CommandExecutor.class)
public interface CommandExecutorInterface {

    void execute(List<String> argouments);


}
