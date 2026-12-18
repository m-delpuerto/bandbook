package bandbook.view;

public interface View {
	void showWelcome();
	void showGoodbye();
	void showMessage(String message);
	void showError(String message);
	
	String[] getPrompt();
}
