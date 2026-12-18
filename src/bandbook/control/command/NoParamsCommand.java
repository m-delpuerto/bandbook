package bandbook.control.command;

import bandbook.control.exception.CommandParseException;
import bandbook.view.Messages;

public abstract class NoParamsCommand extends Command {

	@Override
	public Command create(String[] prompt) throws CommandParseException {
		if (prompt.length > 1) {
			throw new CommandParseException(Messages.COMMAND_INCORRECT_PARAMETER_NUMBER);
		}
		
		return this;
	}
}
