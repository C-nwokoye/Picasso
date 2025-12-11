package picasso.parser.language.expressions;

/**
 * represents the random function in Picasso
 * 
 * @author UJ Nwokoye
 */
public class Random extends NoArgFunction {
	
	private boolean initialized = false;
	private double red, green, blue;

	public Random() {
		super();
	}


	public RGBColor evaluate(double x, double y) {
		
		if (!initialized) {
			red = randomHelper();
			green = randomHelper();
			blue = randomHelper();
			initialized = true;
		}
		
		return new RGBColor(red, green, blue);
	}
	
	public double randomHelper() {
		return RGBColor.COLOR_MIN + (Math.random() * (RGBColor.COLOR_MAX - RGBColor.COLOR_MIN));
	}
	
	public double getRed() {
		return red;
	}


	public double getGreen() {
		return green;
	}


	public double getBlue() {
		return blue;
	}

}
