package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinColor;
import picasso.parser.tokens.Token;

/**
 * handles parsing the perlinColor function
 * 
 * @author UJ Nwokoye
 */
public class PerlinColorAnalyzer extends BinaryFunctionAnalyzer {

	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {

	super.generateExpressionTree(tokens); // return a null value, used to instantiate PerlinColor parameters
	return new PerlinColor(xExp, yExp);
	}
	
}
