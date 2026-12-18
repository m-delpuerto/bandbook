package bandbook;

import bandbook.control.Controller;
import bandbook.logic.AppModel;
import bandbook.logic.BandBookManager;
import bandbook.view.ConsoleView;
import bandbook.view.View;

public class BandBook {

	public static void main(String[] args) {
		AppModel model = new BandBookManager();
		View view = new ConsoleView();
		Controller controller = new Controller(model, view);
		
		controller.run();
	}

}
