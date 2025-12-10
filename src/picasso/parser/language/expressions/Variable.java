package picasso.parser.language.expressions;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.IdentifierAnalyzer;
import picasso.parser.ParseException;

/**
 * Represents a variable
 * 
 * @author Javan Hirwa
 *
 */
public class Variable extends ExpressionTreeNode {

	private String name;

	public Variable(String name) {
		this.name = name;
	}
	
	/**
	 * Evaluates this expression at the given x,y point.
	 * 
	 * @return the color from evaluating the expression. Throws error if the variable is undefined.
	 */

	@Override
	public RGBColor evaluate(double x, double y) {
		ExpressionTreeNode varName = IdentifierAnalyzer.idToExpression.get(name);
        
        if (varName == null) {
            throw new ParseException("Undefined variable: '" + name + "'");
        }
		return varName.evaluate(x, y);
	}

	public String getName() {
		return name;
	}

}
