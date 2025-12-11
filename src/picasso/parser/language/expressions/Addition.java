package picasso.parser.language.expressions;

import picasso.parser.language.CharConstants;
import picasso.parser.language.ExpressionTreeNode;

/**
 * represents the addition operation in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class Addition extends BinaryOperator {
	/**
	 * Create an addition expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 left subtree of the expression tree
	 * @param param2 right rubtree of the expression tree
	 */
	public Addition(ExpressionTreeNode leftTree, ExpressionTreeNode rightTree) {
		super(leftTree, rightTree);
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the addition of the two parameters
	 * 
	 * @return the color from evaluating the addition of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor resultA = leftTree.evaluate(x, y);
		RGBColor resultB = rightTree.evaluate(x, y);
		
		double red = resultA.getRed() + resultB.getRed();
		double green = resultA.getGreen() + resultB.getGreen();
		double blue = resultA.getBlue() + resultB.getBlue();

		return new RGBColor(red, green, blue);
	}

	/**
	 * Helper method for toString method
	 */
	@Override
	protected char getSign() {
		return CharConstants.PLUS;
	}

}
