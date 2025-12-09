package picasso.parser.language.expressions;

import picasso.parser.language.CharConstants;
import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.IdentifierAnalyzer;

public class Equal extends BinaryOperator {

	public Equal(Variable param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
		String name = param1.getName();
		
		if (name.equals("x")||name.equals("y")) {
			throw new IllegalArgumentException("Variable name cannot be x or y");
		}
		
		IdentifierAnalyzer.idToExpression.put(name, param2);
	}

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
