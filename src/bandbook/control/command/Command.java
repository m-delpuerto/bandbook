package bandbook.control.command;

import bandbook.control.exception.CommandExecuteException;
import bandbook.control.exception.CommandParseException;
import bandbook.logic.AppModel;
import bandbook.view.Messages;
import bandbook.view.View;

public abstract class Command {
	
	protected String name = "";
	protected String shortcut = "";
	protected String details = "";
	protected String help = "";
	
	public boolean matchCommand(String str) {
		return str.equalsIgnoreCase(name) || str.equalsIgnoreCase(shortcut);
	}
	
	public abstract Command create(String[] prompt) throws CommandParseException;
	
	public abstract void execute(AppModel model, View view) throws CommandExecuteException;
	
	public String getHelpLine() {
		return Messages.HELP_LINE.formatted(details, help);
	}
}
