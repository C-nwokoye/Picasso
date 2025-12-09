package picasso.view.commands;

import picasso.model.Pixmap;

public class ImageReader extends Reader {
	
	private Evaluator evaluator;

	
	public ImageReader(Evaluator evaluator) {
		super(evaluator);
		this.evaluator = evaluator;
		// TODO Auto-generated constructor stub
	}
	
	public static void execute(Pixmap target, String fileName) {
		target.read(fileName);
	}
}
