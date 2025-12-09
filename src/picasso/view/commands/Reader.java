package picasso.view.commands;

import javax.swing.JFileChooser;
import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 */
public class Reader extends FileCommand<Pixmap> {
	
	ExpressionReader expressionReader;

	/**
	 * Creates a Reader object, which prompts users for image files to open
	 * @param evaluator 
	 */
	public Reader(Evaluator evaluator) {
		super(JFileChooser.OPEN_DIALOG);
		expressionReader = new ExpressionReader(evaluator);
	}

	/**
	 * Displays the image file on the given target.
	 */
	public void execute(Pixmap target) {
		String fileName = getFileName();
		
		if (fileName != null) {
			String fileType = fileName.substring(fileName.length() - 4);
			if (fileType.equals(".txt") || fileType.equals(".exp")) {
				
				expressionReader.execute(target, fileName);
			}
			else
				ImageReader.execute(target, fileName);
		}
	}
}
