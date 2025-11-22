package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

public class Subtraction extends BinaryOperator {
	
	/**
	 * Create a subtraction expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 left subtree of the expression tree
	 * @param param2 right subtree of the expression tree
	 */
	public Subtraction(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
	}

	/**
	 * Evaluates this expression at the given x,y point by evaluating the subtraction of the two parameters
	 * 
	 * @return the color from evaluating the subtraction of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor resultA = rightTree.evaluate(x, y);
		RGBColor resultB = leftTree.evaluate(x, y);
		
		double red = resultA.getRed() - resultB.getRed();
		double green = resultA.getGreen() - resultB.getGreen();
		double blue = resultA.getBlue() - resultB.getBlue();

		return new RGBColor(red, green, blue);
	}

}
