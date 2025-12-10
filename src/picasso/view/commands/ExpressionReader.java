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
public class ExpressionReader {
	
	private Evaluator evaluator;
	
	public ExpressionReader(Evaluator evaluator) {
		this.evaluator = evaluator;
	}
	/**
	 * @param Pixmap target
	 * @param String fileName
	 */
	public void execute(Pixmap target, String fileName) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(fileName));
			String input = reader.readLine();

			while (input != null) {
		
				try {
					target.setName(fileName); //allows gui title to change after refresh
					evaluator.setInput(input);
					evaluator.execute(target);	
				}
				catch (ParseException e) {
					throw new ParseException("Could not parse, check expression to make sure it's valid");
				}
				
				input = reader.readLine();
			}
			
			reader.close();
		}
		catch (IOException e) {
			throw new ParseException(("Could not read expression from file"));
		}
	}


}
