package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the wrap function in the Picasso language.
 * 
 * @author Edison Dokken
 * 
 */
public class Wrap extends UnaryFunction {
	
	private double colorRange = RGBColor.COLOR_MAX - RGBColor.COLOR_MIN;

	/**
	 * Create a wrap expression tree that takes as a parameter the given expression
	 * 
	 * @param param the expression to wrap
	 */
	public Wrap(ExpressionTreeNode param) {
		super(param);
	}
	
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = param.evaluate(x, y);
		double red, green, blue;
		
		//Range for modulo equation is [-1,1)
		//Solution was to check if result is equal to 
		red = wrapEquation(result.getRed());
		if (maxVerifier(result.getRed()))
			red = RGBColor.COLOR_MAX;
		green = wrapEquation(result.getGreen());
		if (maxVerifier(result.getGreen()))
			green = RGBColor.COLOR_MAX;
		blue = wrapEquation(result.getBlue());
		if (maxVerifier(result.getBlue()))
			blue = RGBColor.COLOR_MAX;

		return new RGBColor(red, green, blue);
	}
	
	private double wrapEquation(double resultColor) {
		return ((resultColor - RGBColor.COLOR_MIN) % colorRange + colorRange) % colorRange + RGBColor.COLOR_MIN;
	}
	
	private boolean maxVerifier(double resultColor) {
		return ((((resultColor) - RGBColor.COLOR_MIN) % colorRange == 0)) && (resultColor > 0);
	}

}
