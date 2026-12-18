package bandbook.view;

public class Messages {
	
	public static final String LINE_SEPARATOR = System.lineSeparator();
	
	public static final String VERSION = "0.1";
	
	public static final String APPLICATION_NAME = "BandBook";
	
	public static final String APPLICATION_DESCRIPTION = "repertoire and gig manager";
	
	public static final String TITLE = String.format("%s %s - %s", APPLICATION_NAME, VERSION, APPLICATION_DESCRIPTION);
	
	public static final String WELCOME = TITLE + LINE_SEPARATOR + "Type 'help' to see available commands";
	
	public static final String GOODBYE = "Bye!";
	
	public static final String PROMPT = "Command > ";
	
	public static final String ERROR = "[ERROR] %s";
	
	public static final String UNKNOWN_COMMAND = "Unknown command: %s";
	
	public static final String COMMAND_INCORRECT_PARAMETER_NUMBER = "Incorrect parameter number";
	
	public static final String HELP_AVAILABLE_COMMANDS = "Available commands:";
	
	public static final String HELP_LINE = "   %s: %s";
	
	public static final String COMMAND_HELP_NAME = "help";
	public static final String COMMAND_HELP_SHORTCUT = "h";
	public static final String COMMAND_HELP_DETAILS = "[h]elp";
	public static final String COMMAND_HELP_HELP = "print this help message";
	
	public static final String COMMAND_EXIT_NAME = "exit";
	public static final String COMMAND_EXIT_SHORTCUT = "e";
	public static final String COMMAND_EXIT_DETAILS = "[e]xit";
	public static final String COMMAND_EXIT_HELP = "terminate the program";
	
	public static final String error(String message) {
		return ERROR.formatted(message);
	}
}
