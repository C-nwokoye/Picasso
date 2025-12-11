package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.PerlinBW;
import picasso.parser.tokens.Token;

/**
 * handles parsing the perlinBW function
 * 
 * @author UJ Nwokoye
 */
public class PerlinBWAnalyzer extends BinaryFunctionAnalyzer {
	
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {

	super.generateExpressionTree(tokens); // return a null value, used to instantiate PerlinBW parameters
	return new PerlinBW(xExp, yExp);
	}

}
