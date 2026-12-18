package bandbook.control.command;

import bandbook.control.exception.CommandExecuteException;
import bandbook.logic.AppModel;
import bandbook.view.Messages;
import bandbook.view.View;

public class HelpCommand extends NoParamsCommand {
	
	public HelpCommand() {
		name = Messages.COMMAND_HELP_NAME;
		shortcut = Messages.COMMAND_HELP_SHORTCUT;
		details = Messages.COMMAND_HELP_DETAILS;
		help = Messages.COMMAND_HELP_HELP;
	}

	@Override
	public void execute(AppModel model, View view) throws CommandExecuteException {
		StringBuilder sb = new StringBuilder(Messages.HELP_AVAILABLE_COMMANDS);
		for (Command c : CommandFactory.getAvailableCommands()) {
			sb.append(Messages.LINE_SEPARATOR)
			  .append(c.getHelpLine());
		}
		view.showMessage(sb.toString());
	}

}
