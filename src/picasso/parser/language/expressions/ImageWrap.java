package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

public class ImageWrap extends TriArgFunction {

	/**
	 * Create a subtraction expression tree that takes as parameters the two given expressions
	 * 
	 * @param param1 left subtree of the expression tree
	 * @param param2 right subtree of the expression tree
	 */
	
	
	public ImageWrap(ExpressionTreeNode param1, ExpressionTreeNode param2, ExpressionTreeNode param3) {
		super(param1, param2, param3); // param 1 should be the StringImage token
		xExp = new Wrap(param2);
		yExp = new Wrap(param3);
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the subtraction of the two parameters
	 * 
	 * @return the color from evaluating the subtraction of the expression's parameters
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		RGBColor newX = xExp.evaluate(x,y);
		RGBColor newY = yExp.evaluate(x, y);
		
		return imageFile.evaluate(newX.getBlue(),newY.getBlue()); // could be any .getColor() method
//		RGBColor resultA = rightTree.evaluate(x, y);
//		RGBColor resultB = leftTree.evaluate(x, y);
//				
//		double red = resultA.getRed() - resultB.getRed();
//		double green = resultA.getGreen() - resultB.getGreen();
//		double blue = resultA.getBlue() - resultB.getBlue();

		// return new RGBColor(red, green, blue);
	}
}
