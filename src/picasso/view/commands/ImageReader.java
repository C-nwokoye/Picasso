package picasso.view.commands;

import picasso.model.Pixmap;

/**
 * Static method to read image files
 * 
 * @author Edison Dokken
 *
 */
public class ImageReader extends Reader {
	/**
	 * @param Pixmap target
	 * @param String fileName
	 */
	public static void execute(Pixmap target, String fileName) {
		target.read(fileName);
	}
}
