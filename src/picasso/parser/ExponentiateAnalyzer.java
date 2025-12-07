package picasso.parser;

import java.util.Stack;

import picasso.parser.language.ExpressionTreeNode;
import picasso.parser.language.expressions.Exponentiate;
import picasso.parser.tokens.Token;

/**
 * Handles parsing the exponentiation operation
 * 
 * @author UJ Nwokoye
 */
public class ExponentiateAnalyzer extends OperationAnalyzer {
	@Override
	public ExpressionTreeNode generateExpressionTree(Stack<Token> tokens) {
		super.generateExpressionTree(tokens); // return a null value, used to instantiate leftTree and rightTree
		
		return new Exponentiate(leftTree, rightTree);
	}
}
