package bandbook.control.exception;

public class CommandExecuteException extends ApplicationException {

	private static final long serialVersionUID = 1L;

	public CommandExecuteException(String message) {
		super(message);
	}
	
	public CommandExecuteException(String message, Throwable cause) {
		super(message, cause);
	}

}
