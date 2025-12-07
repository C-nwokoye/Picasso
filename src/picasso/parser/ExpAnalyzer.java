package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exp;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the exp function
 * 
 * @author UJ Nwokoye
 */
public class ExpAnalyzer extends UnaryFunctionAnalyzer {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		// method in Unary function pops the token 
		return new Exp(super.generateExpressionTree(tokens));
	}
}
