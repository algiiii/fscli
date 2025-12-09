package business.commands.commandpool;

import business.FileSystem.FileSystem;
import business.commands.CommandArguments;
import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.List;

@Singleton
public class LnCommand extends ICommand {


    @Override
    public void execute(CommandArguments arguments) {

        String source = arguments.getOperand(0);
        String target = arguments.getOperand(1);
        if (arguments.hasFlag('s'))
            fs.createSoftLink(source, target);
        else
            fs.createHardLink(source, target);

    }

}
