package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the wrap function in the Picasso language.
 * 
 * @author Edison Dokken
 * 
 */
public class Wrap extends UnaryFunction {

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
		double colorRange = RGBColor.COLOR_MAX - RGBColor.COLOR_MIN;
		
		//Range for modulo equation is [-1,1)
		//Solution was to check if result is equal to 
		red = ((result.getRed() - RGBColor.COLOR_MIN) % colorRange + colorRange) % colorRange + RGBColor.COLOR_MIN;
		if ((((result.getRed() - RGBColor.COLOR_MIN) % colorRange == 0)) && (result.getRed() > 0))
			red = RGBColor.COLOR_MAX;
		green = ((result.getGreen() - RGBColor.COLOR_MIN) % colorRange + colorRange) % colorRange + RGBColor.COLOR_MIN;
		if ((((result.getGreen() - RGBColor.COLOR_MIN) % colorRange == 0)) && (result.getGreen() > 0))
			green = RGBColor.COLOR_MAX;
		blue = ((result.getBlue() - RGBColor.COLOR_MIN) % colorRange + colorRange) % colorRange + RGBColor.COLOR_MIN;
		if ((((result.getBlue() - RGBColor.COLOR_MIN) % colorRange == 0)) && (result.getBlue() > 0))
			blue = RGBColor.COLOR_MAX;

		return new RGBColor(red, green, blue);
	}

}
