package picasso.parser.language.expressions;

import picasso.model.ImprovedNoise;
import picasso.parser.language.ExpressionTreeNode;

/**
 * represents the perlinBW function in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class PerlinBW extends BinaryFunction {
	
	/**
	 * Creates a perlinBW expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 the first parameter of the function
	 * @param param2 the second parameter of the function
	 */
	public PerlinBW(ExpressionTreeNode param1,  ExpressionTreeNode param2) {
		super(param1, param2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the noise in greyscale of the two parameters
	 * 
	 * @return the color from evaluating the noise of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor param1 = this.param1.evaluate(x, y);
		RGBColor param2 = this.param2.evaluate(x, y);
		
		double grey = ImprovedNoise.noise(param1.getRed() + param2.getRed(), param1.getGreen() + param2.getGreen(),
				param1.getBlue() + param2.getBlue());
		return new RGBColor(grey, grey, grey);
	}
}
