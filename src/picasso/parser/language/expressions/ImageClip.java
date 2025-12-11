package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * Represents the imageClip function in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class ImageClip extends TriArgFunction {
	/**
	 * Create a imageWrap expression tree that takes as parameters an image file, an x expression, and a y expression
	 * 
	 * @param param1 stringImage token used to access an image
	 * @param param2 left subtree of the expression tree
	 * @param param3 right subtree of the expression tree
	 */
	public ImageClip(ExpressionTreeNode param1, ExpressionTreeNode param2, ExpressionTreeNode param3) {
		super(param1, param2, param3); // param 1 should be the StringImage token
		xExp = new Clamp(xExp);
		yExp = new Clamp(yExp);
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the clip of the corresponding point in the given image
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
