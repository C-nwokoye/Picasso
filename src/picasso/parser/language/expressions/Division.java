package picasso.parser.language.expressions;

import picasso.parser.language.CharConstants;
import picasso.parser.language.ExpressionTreeNode;

/**
 * represents the division operation in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class Division extends BinaryOperator {

	/**
	 * Create a Division expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 left subtree of the expression tree
	 * @param param2 right subtree of the expression tree
	 */
	public Division(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the division of the two parameters
	 * 
	 * @return the color from evaluating the division of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor resultA = leftTree.evaluate(x, y);
		RGBColor resultB = rightTree.evaluate(x, y);
		
		double red = resultA.getRed() / resultB.getRed();
		double green = resultA.getGreen() / resultB.getGreen();
		double blue = resultA.getBlue() / resultB.getBlue();

		return new RGBColor(red, green, blue);
	}
	
	/**
	 * Helper method for toString method
	 */
	@Override
	protected char getSign() {
		return CharConstants.SLASH;
	}
}
