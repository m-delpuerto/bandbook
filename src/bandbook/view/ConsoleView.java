package bandbook.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ConsoleView implements View {
	
	private static final Pattern WORD = Pattern.compile("\"([^\"]*)\"|(\\S+)");

	private final Scanner scanner = new Scanner(System.in);

	@Override
	public void showWelcome() {
	    show(Messages.WELCOME);
	}

	@Override
	public void showGoodbye() {
		System.out.println(Messages.GOODBYE);
	}

	@Override
	public void showMessage(String message) {
	    show(message);
	}

	@Override
	public void showError(String message) {
	    show(Messages.error(message));
	}

	private void show(String text) {
	    System.out.println(text);
	    System.out.println();
	}

	@Override
	public String[] getPrompt() {
		System.out.print(Messages.PROMPT);
	    String line = scanner.nextLine().trim();

	    if (line.isEmpty()) {
	        return new String[0];
	    }

	    System.out.println();

	    List<String> words = new ArrayList<>();
	    Matcher matcher = WORD.matcher(line);
	    while (matcher.find()) {
	        if (matcher.group(1) != null) {
	            words.add(matcher.group(1));
	        } else {
	            words.add(matcher.group(2));
	        }
	    }
	    return words.toArray(new String[0]);
	}
	
}
