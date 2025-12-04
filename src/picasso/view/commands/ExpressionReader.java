package picasso.view.commands;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import picasso.model.Pixmap;

public class ExpressionReader extends Reader {
	
	public static void execute(Pixmap target, String fileName) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			String input = reader.readLine();
			if (input.substring(0, 2).equals("//"))
				input = reader.readLine();
			reader.close();
			Evaluator expression = new Evaluator(input);
			expression.execute(target);	
		}
		catch (IOException e) {
			System.err.print("Incorrect File Type. Must be .txt or .exp");
		}
	}

}
