package bandbook.control.command;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import bandbook.control.exception.CommandParseException;
import bandbook.view.Messages;

public class CommandFactory {
	private static final List<Command> AVAILABLE_COMMANDS = Arrays.asList(
			new HelpCommand(),
			new ExitCommand()
			);
	
	public static Command parse(String[] prompt) throws CommandParseException {
		for (Command c : AVAILABLE_COMMANDS) {
			if (c.matchCommand(prompt[0])) {
				return c.create(prompt);
			}
		}
		
		throw new CommandParseException(Messages.UNKNOWN_COMMAND.formatted(prompt[0]));
	}
	
	public static List<Command> getAvailableCommands() {
		return Collections.unmodifiableList(AVAILABLE_COMMANDS);
	}
}
