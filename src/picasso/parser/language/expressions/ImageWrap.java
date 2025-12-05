package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the imageWrap function in Picasso
 * 
 * @author UJ Nwokoye
 */
public class ImageWrap extends TriArgFunction {

	/**
	 * Create a imageWrap expression tree that takes as parameters an image file, an x expression, and a y expression
	 * 
	 * @param param1 stringImage token used to access an image
	 * @param param2 left subtree of the expression tree
	 * @param param3 right subtree of the expression tree
	 */
	public ImageWrap(ExpressionTreeNode param1, ExpressionTreeNode param2, ExpressionTreeNode param3) {
		super(param1, param2, param3); // param 1 should be the StringImage token
		System.out.println(this);
		xExp = new Wrap(xExp);
		yExp = new Wrap(yExp);
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the wrap of the corresponding point in the given image
	 * 
	 * @return the color from evaluating the wrap of the given image
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		
		
		RGBColor newX = xExp.evaluate(x,y);
		RGBColor newY = yExp.evaluate(x, y);
		
		return imageFile.evaluate(newX.getBlue(),newY.getBlue()); // could be any .getColor() method

	}
}
