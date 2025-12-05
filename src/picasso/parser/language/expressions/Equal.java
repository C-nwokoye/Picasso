package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.IdentifierAnalyzer;

public class Equal extends BinaryOperator {

	public Equal(Variable param1, ExpressionTreeNode param2) {
		super(param1, param2);
		
		String name = param1.getName();
		Variable leftTree = new Variable(name);
		ExpressionTreeNode rightTree = leftTree;
		
		IdentifierAnalyzer.idToExpression.put(name, rightTree);
	}

	@Override
	public RGBColor evaluate(double x, double y) {

		return new RGBColor(-1,-1,-1);
	}
}
