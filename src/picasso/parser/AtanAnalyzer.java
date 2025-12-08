package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Atan;
import picasso.parser.tokens.Token;

/**
 * Handles the parsing of the atan function token in the Picasso language
 * 
 * @author UJ Nwokoye
 */
public class AtanAnalyzer extends UnaryFunctionAnalyzer {
	
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		
		return new Atan(super.generateExpressionTree(tokens));
	}

}
