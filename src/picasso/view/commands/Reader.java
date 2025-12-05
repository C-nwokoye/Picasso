package picasso.view.commands;

import javax.swing.JFileChooser;
import picasso.model.Pixmap;
import picasso.util.FileCommand;

/**
 * Open the chosen image file and display in the Pixmap target.
 * 
 * @author Robert C Duvall
 * @author Edison Dokken
 */
public class Reader extends FileCommand<Pixmap> {

	/**
	 * Creates a Reader object, which prompts users for files to open
	 */
	public Reader() {
		super(JFileChooser.OPEN_DIALOG);
	}

	/**
	 * Verifies type of file, and sends to appropriate static method
	 */
	public void execute(Pixmap target) {
		String fileName = getFileName();
		
		if (fileName != null) {
			String fileType = fileName.substring(fileName.length() - 4);
			if (fileType.equals(".txt") || fileType.equals(".exp")) {
				ExpressionReader.execute(target, fileName);
			}
			else
				ImageReader.execute(target, fileName);
		}
	}
}
