package bandbook.control.command;

import bandbook.control.exception.CommandExecuteException;
import bandbook.logic.AppModel;
import bandbook.view.Messages;
import bandbook.view.View;

public class ExitCommand extends NoParamsCommand {
	
	public ExitCommand() {
		name = Messages.COMMAND_EXIT_NAME;
		shortcut = Messages.COMMAND_EXIT_SHORTCUT;
		details = Messages.COMMAND_EXIT_DETAILS;
		help = Messages.COMMAND_EXIT_HELP;
	}

	@Override
	public void execute(AppModel model, View view) throws CommandExecuteException {
		model.exit();
	}

}
