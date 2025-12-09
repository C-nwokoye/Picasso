package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * represents the perlinColor function in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class PerlinColor extends BinaryFunction {

	/**
	 * Creates a perlinColor expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 the first parameter of the function
	 * @param param2 the second parameter of the function
	 */
	public PerlinColor(ExpressionTreeNode param1,  ExpressionTreeNode param2) {
		super(param1, param2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the noise in of the two parameters
	 * 
	 * @return the color from evaluating the noise of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor param1 = this.param1.evaluate(x, y);
		RGBColor param2 = this.param2.evaluate(x, y);
		
		double red = ImprovedNoise.noise(param1.getRed() + 0.3, param2.getRed() + 0.3, 0);
		double blue = ImprovedNoise.noise(param1.getBlue() + 0.1, param2.getBlue() + 0.1, 0);
		double green = ImprovedNoise.noise(param1.getGreen() - 0.8, param2.getGreen() - 0.8, 0);
		return new RGBColor(red, green, blue);
	}
	
}
