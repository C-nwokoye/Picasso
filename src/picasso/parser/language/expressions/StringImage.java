package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

import java.io.File;
import java.io.FileNotFoundException;

import picasso.model.Pixmap;

/**
 * Used to represent an image file
 * 
 * @author UJ Nwokoye
 */
public class StringImage extends ExpressionTreeNode {
	
	Pixmap img;
	public String filename;
	private final static String DIRECTORY = "images/"; 
	private final static int DOMAIN_MAX = 1;
	private final static int DOMAIN_MIN = -1;
	
	/**
	 * Creates a StringImage expression tree node which represent an image file from the given parameter
	 * 
	 * @throws FileNotFoundException if the given image file is not present in the set directory
	 * @param filename the name of the image file to be accessed
	 */
	public StringImage(String filename) throws FileNotFoundException {
		this.filename = filename;
		String path = DIRECTORY + filename;
		
		if (!(new File(path).exists())){
			throw new FileNotFoundException("the passed file does not exist within the " + DIRECTORY + " directory");
		}
		img = new Pixmap(path);
	}
	
	public StringImage() {
		filename = "";
		img = new Pixmap(); // default image, 300 x 300 pixels, black
	}
	
	/**
	 * converts the Picasso scale to the image's scale, 0 - bound
	 * 
	 * @param domain the value in the domain to be converted
	 * @param bound the maximum size (pixels) of either the length or width of the image
	 * @return the pixel coordinate in the image that corresponds to the passed domain value
	 */
	public static int conversion(double domain, int bound) {   
		if ((domain < DOMAIN_MIN) || (domain > DOMAIN_MAX)){
			StringBuilder s = new StringBuilder("domain must be within the range ");
			s.append(DOMAIN_MIN);
			s.append(" to ");
			s.append(DOMAIN_MAX);
			throw new IllegalArgumentException(s.toString());
		}
		int range = DOMAIN_MAX - DOMAIN_MIN; 
		double percentage = (domain-DOMAIN_MIN) / range;
		
		return (int) (percentage*bound);
	}
	
	public String toString() {
		return filename;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}
		if (!(o instanceof StringImage)) {
			return false;
		}
		if (o.getClass() != this.getClass()) {
			return false;
		}

		StringImage si = (StringImage) o;
		if (!this.filename.equals(si.filename)) {
			return false;
		}
		return true;
	}
	
	/**
	 * Evaluates the image using the x, y coordinates in the domain, mapping them to pixels within the image
	 * 
	 * @return the color of the pixel at the point corresponding to the passed x and y values
	 * @see picasso.parser.language.ExpressionTreeNode#evaluate(double, double)
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		int newX = conversion(x, img.getSize().width-1);
		int newY = conversion(y, img.getSize().height-1);
		
		return new RGBColor(img.getColor(newX, newY)); // returns the color at the given coordinates
		
	}
	
//	public static void main(String[] args) { // for testing purposes
//		System.out.println(conversion(-2,600));
//		System.out.println(conversion(0,600));
//
//	}

}
