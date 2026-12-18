package bandbook.logic;

public class BandBookManager implements AppModel {
	
	private boolean finished;
	
	public BandBookManager() {
		finished = false;
	}

	@Override
	public void exit() {
		finished = true;
	}

	@Override
	public boolean isFinished() {
		return finished;
	}

}
