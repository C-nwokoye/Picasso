package picasso.view.commands;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JFileChooser;
import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 */
public class Reader extends FileCommand<Pixmap> {

	/**
	 * Creates a Reader object, which prompts users for image files to open
	 */
	public Reader() {
		super(JFileChooser.OPEN_DIALOG);
	}

	/**
	 * Displays the image file on the given target.
	 */
	public void execute(Pixmap target) {
		String fileName = getFileName();
		if (fileName != null) {
		if (fileName.substring(fileName.length()- 3 ).equals("txt")) {
			try {
				BufferedReader reader = new BufferedReader(new FileReader(fileName));
				String input = reader.readLine();
				reader.close();
				Evaluator expression = new Evaluator(input);
				expression.execute(target);
				
			}
			catch (IOException e) {
				System.err.print("Incorrect File Type. Must be .txt");
			}
		}
		else
			target.read(fileName);
	}
	}
}
