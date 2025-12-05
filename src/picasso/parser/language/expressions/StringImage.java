package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;
import picasso.model.Pixmap;


public class StringImage extends ExpressionTreeNode {
	
	Pixmap img;
	String filename;
	private final static int DOMAIN_MAX = 1;
	private final static int DOMAIN_MIN = -1;
	
	public StringImage(String filename) {
		this.filename = filename;
		String path = "images/" + filename;
		img = new Pixmap(path);

	}
	
	public static int conversion(double domain, int bound) { // converts the Picasso scale to the image's scale, 0 - bound 
		int range = DOMAIN_MAX - DOMAIN_MIN; 
		double percentage = (domain-DOMAIN_MIN) / range;
		
		return (int) (percentage*bound);
	}
	
	public String toString() {
		return filename;
	}

	@Override
	public RGBColor evaluate(double x, double y) {
		
		int newX = conversion(x, img.getSize().width-1);
		int newY = conversion(y, img.getSize().height-1);
		
		return new RGBColor(img.getColor(newX, newY)); // returns the color at the given coordinates
		
	}
	
//	public static void main(String[] args) { for testing purposes
//		System.out.println(conversion(-1,600));
//		System.out.println(conversion(0,600));
//	}

}
