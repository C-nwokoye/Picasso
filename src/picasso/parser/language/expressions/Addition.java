package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

public class Addition extends BinaryOperator {
	/**
	 * Create an addition expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 TODO
	 * @param param2 TODO
	 */
	public Addition(ExpressionTreeNode param1, ExpressionTreeNode param2) {
		super(param1, param2);
	}


	/**
	 * Evaluates this expression at the given x,y point by evaluating the addition of the two parameters
	 * 
	 * @return the color from evaluating the addition of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor resultA = param1.evaluate(x, y);
		RGBColor resultB = param2.evaluate(x, y);
		
		double red = resultA.getRed() + resultB.getRed();
		double green = resultA.getGreen() + resultB.getGreen();
		double blue = resultA.getBlue() + resultB.getBlue();

		return new RGBColor(red, green, blue);
	}

}
