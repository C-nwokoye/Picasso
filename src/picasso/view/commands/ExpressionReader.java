package picasso.view.commands;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import picasso.model.Pixmap;
import picasso.parser.ParseException;


/**
 * Static method to read expression files
 * 
 * @author Edison Dokken
 *
 */
public class ExpressionReader extends Reader {
	
	/**
	 * @param Pixmap target
	 * @param String fileName
	 */
	public static void execute(Pixmap target, String fileName) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			String input = reader.readLine();
			if (input.substring(0, 2).equals("//"))
				input = reader.readLine();
			reader.close();
			target.setName(fileName);
			Evaluator expression = new Evaluator(input);
			
			try {
				expression.execute(target);	
			}
			catch (ParseException e) {
				throw new ParseException("Could not parse, check expression to make sure it's valid");
			}
		}
		catch (IOException e) {
			throw new ParseException(("Could not read expression from file"));
		}
	}

}
