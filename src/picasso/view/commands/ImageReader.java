package picasso.view.commands;

import picasso.model.Pixmap;

public class ImageReader extends Reader {

	public static void execute(Pixmap target, String fileName) {
		target.read(fileName);
	}
}
