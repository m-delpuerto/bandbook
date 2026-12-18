package bandbook.control.exception;

public class CommandParseException extends ApplicationException {

	private static final long serialVersionUID = 1L;

	public CommandParseException(String message) {
		super(message);
	}
	
	public CommandParseException(String message, Throwable cause) {
		super(message, cause);
	}
	
}
