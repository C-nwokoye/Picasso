package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Equals extends BinaryOperator {
	
	private static Map <Variable, ExpressionTreeNode> var = new HashMap <Variable, ExpressionTreeNode>();

	public Equals(Variable param1, ExpressionTreeNode param2) {
		super(param1, param2);
		// TODO Auto-generated constructor stub
	}

	@Override
	public RGBColor evaluate(double x, double y) {

		return new RGBColor(-1,-1,-1);
	}
}
