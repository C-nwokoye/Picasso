package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

/**
 * represents the negation operation in the picasso language
 * 
 * @author UJ Nwokoye
 */
public class Negation extends ExpressionTreeNode { 

	ExpressionTreeNode exp;
	
	/**
	 * Create a Negation expression tree that takes as a parameter the given expression
	 * 
	 * @param exp the subtree of the expression tree
	 */
	public Negation(ExpressionTreeNode exp) {
		this.exp = exp;
	}
	
	/**
	 * Evaluates this expression at the given x,y point by evaluating the negation of the parameter
	 * 
	 * @return the color from evaluating the negaion of the expression's parameter
	 */
	@Override
	public RGBColor evaluate(double x, double y) {
		RGBColor result = exp.evaluate(x, y);
		
		double red = -(result.getRed());
		double green = -(result.getGreen());
		double blue = -(result.getBlue());

		return new RGBColor(red, green, blue);
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) {
			return true;
		}

		if (o.getClass() != this.getClass()) {
			return false;
		}

		Negation n = (Negation) o;

		// check if their parameters are equal
		if (!this.exp.equals(n.exp)) {
			return false;
		}
		return true;
		
	}
	
	@Override
	public String toString() {
		return "!"+exp;
	}
	
	
	
}
