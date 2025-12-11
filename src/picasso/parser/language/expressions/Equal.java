package picasso.parser.language.expressions;

import picasso.parser.language.CharConstants;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.IdentifierAnalyzer;

/**
 * Handles variable assignment.
 * 
 * @author Javan Hirwa
 * 
 */

public class Equal extends BinaryOperator {
	
	/**
	 * Create an equal expression tree that takes the variable as the left parameter and the rest of the expression as the right.
	 * 
	 * @param parameters are the variable name and the expression.
	 */

	public Equal(Variable param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
		String name = param1.getName();
		
		if (name.equals("x")||name.equals("y")||name.equals("t")) {
			throw new IllegalArgumentException("Variable name cannot be x or y");
		}
		
		IdentifierAnalyzer.setVariable(name, param2);
	}
	
	/**
	 * Evaluates this expression at the given x,y point.
	 * 
	 * @return a black screen to show that the assignment was successful. Assigning shouldn't return anything except the black screen but using that variable afterwards should.
	 */

	@Override
	public RGBColor evaluate(double x, double y) {
		return new RGBColor(-1,-1,-1);
	}
	
	/**
	 * Helper method for toString method
	 */
	@Override
	protected char getSign() {
		return CharConstants.EQUAL;
	}
}
