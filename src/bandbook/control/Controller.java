package bandbook.control;

import bandbook.control.command.Command;
import bandbook.control.command.CommandFactory;
import bandbook.control.exception.ApplicationException;
import bandbook.logic.AppModel;
import bandbook.view.View;

public class Controller {
	
	private final AppModel model;
	private final View view;
	
	public Controller(AppModel model, View view) {
		this.model = model;
		this.view = view;
	}
	
	public void run() {
		view.showWelcome();
		
		while(!model.isFinished()) {
			String[] prompt = view.getPrompt();
			if (prompt.length > 0) {
				try {
					Command command = CommandFactory.parse(prompt);
					command.execute(model, view);
				} catch (ApplicationException ae) {
					view.showError(ae.getMessage());
				}
			}
		}
		
		view.showGoodbye();
	}
}
